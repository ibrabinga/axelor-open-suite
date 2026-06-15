package com.axelor.apps.pispi.service;

import com.axelor.apps.base.db.Company;
import com.axelor.apps.pispi.db.PispiConfig;
import com.axelor.apps.base.AxelorException;

public interface PispiConfigService {

    /**
     * Retourne la configuration PI-SPI pour une société donnée.
     * Lève une exception si aucune configuration n'est trouvée.
     */
    PispiConfig getPispiConfig(Company company) throws AxelorException;

    /**
     * Retourne la configuration PI-SPI de la société courante.
     */
    PispiConfig getPispiConfig() throws AxelorException;
}