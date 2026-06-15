package com.axelor.apps.pispi.web;

import com.axelor.apps.pispi.db.PispiConfig;
import com.axelor.apps.pispi.service.PispiApiClientService;
import com.axelor.apps.base.AxelorException;
import com.axelor.inject.Beans;
import com.axelor.rpc.ActionRequest;
import com.axelor.rpc.ActionResponse;

public class PispiConfigController {

    public void testerConnexion(
            ActionRequest request, ActionResponse response) {

        try {
            PispiConfig config =
                    request.getContext().asType(PispiConfig.class);

            // Récupérer le token OAuth2
            String token = Beans.get(PispiApiClientService.class)
                    .getAccessToken(config);

            // Afficher un message de succès
            response.setInfo(
                    " Connexion réussie ! Token obtenu : "
                            + token.substring(0, 20) + "...");

        } catch (AxelorException e) {
            response.setError(
                    " Erreur de connexion : " + e.getMessage());
        } catch (Exception e) {
            response.setError(
                    " Erreur inattendue : " + e.getMessage());
        }
    }
}