package com.chaaw.service;

import com.chaaw.model.Company;
import com.chaaw.model.Job;
import com.chaaw.repository.CompanyRepository;
import com.chaaw.repository.JobRepository;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class JobService {

    @Inject JobRepository jobs;
    @Inject CompanyRepository companies;

    public List<Job> list(String keyword, String companyName, int page, int size) {
        PanacheQuery<Job> q = jobs.search(keyword, companyName);
        return jobs.pageLatest(q, page, size).list();
    }

    public Job get(String id) {
        return jobs.findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Job not found"));
    }

    @Transactional
    public Job create(String companyId, String title, String description) {
        if (companyId == null || companyId.isBlank()) throw new BadRequestException("companyId is required");
        if (title == null || title.isBlank()) throw new BadRequestException("title is required");

        Company c = companies.findByIdOpt(companyId)
                .orElseThrow(() -> new NotFoundException("Company not found"));

        Job j = new Job();
        j.setCompany(c);
        j.setTitle(title.trim());
        j.setDescription(description);
        jobs.persist(j);
        return j;
    }
}
