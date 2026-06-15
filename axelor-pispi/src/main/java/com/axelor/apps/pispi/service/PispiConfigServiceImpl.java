package com.axelor.apps.pispi.service;

import com.axelor.apps.base.db.Company;
import com.axelor.apps.base.db.repo.CompanyRepository;
import com.axelor.apps.pispi.db.PispiConfig;
import com.axelor.apps.pispi.db.repo.PispiConfigRepository;
import com.axelor.apps.base.AxelorException;
import com.axelor.apps.base.db.repo.TraceBackRepository;
import com.google.inject.Inject;
import com.axelor.auth.AuthUtils;

public class PispiConfigServiceImpl implements PispiConfigService {

    protected PispiConfigRepository pispiConfigRepository;

    @Inject
    public PispiConfigServiceImpl(
            PispiConfigRepository pispiConfigRepository) {
        this.pispiConfigRepository = pispiConfigRepository;
    }

    @Override
    public PispiConfig getPispiConfig(Company company) throws AxelorException {

        PispiConfig config =
                pispiConfigRepository
                        .all()
                        .filter("self.company = :company")
                        .bind("company", company)
                        .fetchOne();

        if (config == null) {
            throw new AxelorException(
                    TraceBackRepository.CATEGORY_CONFIGURATION_ERROR,
                    "Aucune configuration PI-SPI trouvée pour la société : %s",
                    company.getName());
        }
        return config;
    }

    @Override
    public PispiConfig getPispiConfig() throws AxelorException {
        Company company = AuthUtils.getUser().getActiveCompany();
        return getPispiConfig(company);
    }

}