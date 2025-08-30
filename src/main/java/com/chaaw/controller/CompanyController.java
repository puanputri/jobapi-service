package com.chaaw.controller;

import com.chaaw.model.Company;
import com.chaaw.service.CompanyService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/v1/companies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CompanyController {
    @Inject
    CompanyService companyService;

    @GET
    public Response getCompanies() {
        List<Company> companies = companyService.getCompanies();
        return Response.status(Response.Status.OK).entity(companies).build();
    }
}
