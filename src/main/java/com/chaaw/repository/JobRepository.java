package com.chaaw.repository;

import com.chaaw.model.Job;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class JobRepository implements PanacheRepositoryBase<Job, String> {

    /** Search by keyword in title/description (case-insensitive) + optional companyName filter */
    public PanacheQuery<Job> search(String keyword, String companyName) {
        String kw = (keyword == null || keyword.isBlank()) ? null : "%" + keyword.toLowerCase() + "%";
        String cn = (companyName == null || companyName.isBlank()) ? null : companyName.toLowerCase();

        if (kw != null && cn != null) {
            return find("""
                select j from Job j join j.company c
                where (lower(j.title) like ?1 or lower(j.description) like ?1)
                  and lower(c.name) = ?2
            """, kw, cn);
        } else if (kw != null) {
            return find("lower(title) like ?1 or lower(description) like ?1", kw);
        } else if (cn != null) {
            return find("lower(company.name) = ?1", cn);
        } else {
            return findAll();
        }
    }

    public PanacheQuery<Job> pageLatest(PanacheQuery<Job> base, int page, int size) {
        return base.page(Page.of(Math.max(page, 0), Math.max(size, 1)));
    }
}
