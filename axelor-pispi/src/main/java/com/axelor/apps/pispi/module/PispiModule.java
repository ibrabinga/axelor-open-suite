package com.axelor.apps.pispi.module;

import com.axelor.app.AxelorModule;
import com.axelor.apps.hr.service.bankorder.BankOrderValidationServiceHRImpl;
import com.axelor.apps.pispi.service.PispiApiClientService;
import com.axelor.apps.pispi.service.PispiApiClientServiceImpl;
import com.axelor.apps.pispi.service.PispiConfigService;
import com.axelor.apps.pispi.service.PispiConfigServiceImpl;
//import com.axelor.apps.pispi.service.PispiPaymentService;
//import com.axelor.apps.pispi.service.PispiPaymentServiceImpl;
//import com.axelor.apps.pispi.service.BankOrderValidationServicePispiImpl;

public class PispiModule extends AxelorModule {

    @Override
    protected void configure() {

        // Service de configuration PI-SPI
        bind(PispiConfigService.class).to(PispiConfigServiceImpl.class);

        // Client HTTP vers l'API PI-SPI BCEAO
        bind(PispiApiClientService.class).to(PispiApiClientServiceImpl.class);

        // Service principal de paiement PI-SPI
        //bind(PispiPaymentService.class).to(PispiPaymentServiceImpl.class);

        // Surcharge du service de validation Axelor
        // Quand Axelor demande BankOrderValidationService,
        // il recevra notre version PI-SPI
        /*bind(BankOrderValidationService.class)
                .to(BankOrderValidationServicePispiImpl.class);*/
        /*bind(BankOrderValidationServiceHRImpl.class)
                .to(BankOrderValidationServicePispiImpl.class);*/
    }
}