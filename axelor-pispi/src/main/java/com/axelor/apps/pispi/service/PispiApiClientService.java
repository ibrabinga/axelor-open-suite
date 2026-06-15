package com.axelor.apps.pispi.service;

import com.axelor.apps.pispi.db.PispiConfig;
import com.axelor.apps.base.AxelorException;
import java.util.Map;

public interface PispiApiClientService {

    /**
     * Obtenir un token OAuth2 via Client Credentials
     */
    String getAccessToken(PispiConfig config) throws AxelorException;

}