package com.chaaw.service;

import com.chaaw.model.Company;
import com.chaaw.repository.CompanyRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


import java.util.List;

@ApplicationScoped
public class CompanyService {

    @Inject
    CompanyRepository companyRepository;

    public List<Company> getCompanies() {
        return companyRepository.listAll();
    }
}
