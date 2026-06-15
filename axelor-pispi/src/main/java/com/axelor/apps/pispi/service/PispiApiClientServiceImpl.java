package com.axelor.apps.pispi.service;

import com.axelor.apps.pispi.db.PispiConfig;
import com.axelor.apps.base.AxelorException;
import com.axelor.apps.base.db.repo.TraceBackRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.inject.Inject;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.time.LocalDateTime;

public class PispiApiClientServiceImpl implements PispiApiClientService {

    protected ObjectMapper objectMapper;
    private String cachedToken = null;
    private LocalDateTime tokenExpiresAt = null;

    @Inject
    public PispiApiClientServiceImpl() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public String getAccessToken(PispiConfig config)
            throws AxelorException {

        // Vérifier si le token en cache est encore valide
        // (avec 60 secondes de marge de sécurité)
        if (cachedToken != null
                && tokenExpiresAt != null
                && LocalDateTime.now().isBefore(
                tokenExpiresAt.minusSeconds(60))) {
            return cachedToken;
        }

        // Sinon, récupérer un nouveau token
        return refreshToken(config);
    }

    private String refreshToken(PispiConfig config)
            throws AxelorException {
        try {
            URL url = new URL(config.getTokenUrl());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type",
                    "application/x-www-form-urlencoded");

            // Corps de la requête OAuth2
            // client_id et client_secret dans le body (pas en Basic)
            String body = "grant_type=client_credentials"
                    + "&client_id=" + config.getClientId()
                    + "&client_secret=" + config.getClientSecret()
                    + "&scope=s1,s2";

            try (OutputStream os = conn.getOutputStream()) {
                os.write(body.getBytes(StandardCharsets.UTF_8));
            }

            // Lire la réponse
            String response = lireReponse(conn);
            Map<String, Object> json =
                    objectMapper.readValue(response, Map.class);

            if (!json.containsKey("access_token")) {
                throw new AxelorException(
                        TraceBackRepository.CATEGORY_CONFIGURATION_ERROR,
                        "Impossible d'obtenir un token OAuth2 : %s",
                        response);
            }

            // Mettre en cache le token et sa date d'expiration
            cachedToken = (String) json.get("access_token");
            int expiresIn = (Integer) json.getOrDefault(
                    "expires_in", 3600);
            tokenExpiresAt = LocalDateTime.now()
                    .plusSeconds(expiresIn);

            return cachedToken;

        } catch (IOException e) {
            throw new AxelorException(
                    TraceBackRepository.CATEGORY_CONFIGURATION_ERROR,
                    "Erreur connexion OAuth2 PI-SPI : %s",
                    e.getMessage());
        }
    }

    protected String lireReponse(HttpURLConnection conn) throws IOException {
        Scanner scanner;
        try {
            scanner = new Scanner(conn.getInputStream(),
                    StandardCharsets.UTF_8.name());
        } catch (IOException e) {
            scanner = new Scanner(conn.getErrorStream(),
                    StandardCharsets.UTF_8.name());
        }
        StringBuilder sb = new StringBuilder();
        while (scanner.hasNextLine()) {
            sb.append(scanner.nextLine());
        }
        scanner.close();
        return sb.toString();
    }

}