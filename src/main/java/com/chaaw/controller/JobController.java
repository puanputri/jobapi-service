package com.chaaw.controller;

import com.chaaw.model.Job;
import com.chaaw.service.JobService;
import jakarta.inject.Inject;
import jakarta.validation.constraints.NotBlank;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.Serializable;
import java.net.URI;
import java.util.List;
import java.util.Map;

@Path("/v1/jobs")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class JobController {

    @Inject JobService jobService;

    // DTO lokal (tidak mengubah entity)
    public static class CreateReq {
        @NotBlank public String companyId;
        @NotBlank public String title;
        public String description;
    }

    /** a) POST a new job posting */
    @POST
    public Response create(CreateReq req) {
        Job j = jobService.create(req.companyId, req.title, req.description);
        // return payload ringkas agar aman dari recursion JSON
        return Response.created(URI.create("/v1/jobs/" + j.getId()))
                .entity(Map.of(
                        "id", j.getId(),
                        "title", j.getTitle(),
                        "description", j.getDescription(),
                        "companyId", j.getCompany().getId(),
                        "createdAt", j.getCreatedAt()
                ))
                .build();
    }

    /**
     * b) GET list of jobs (latest first) + optional filters keyword & companyName, with pagination
     */
    @GET
    public List<Job> list(
            @QueryParam("keyword") String keyword,
            @QueryParam("companyName") String companyName,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size
    ) {
        return jobService.list(keyword, companyName, page, size);
    }

}
