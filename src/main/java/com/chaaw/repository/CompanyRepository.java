package com.chaaw.repository;

import com.chaaw.model.Company;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class CompanyRepository implements PanacheRepositoryBase<Company, String> {
    public Optional<Company> findByIdOpt(String id) {
        return findByIdOptional(id);
    }
}
