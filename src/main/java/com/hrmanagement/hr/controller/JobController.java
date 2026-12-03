
package com.hrmanagement.hr.controller;

import com.hrmanagement.hr.entity.Job;
import com.hrmanagement.hr.service.JobService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // Get all jobs
    @GetMapping
    public List<Job> findAll() {
        return service.findAll();
    }

    // Get job by ID
    @GetMapping("/{id}")
    public Job findById(@PathVariable String id) {
        return service.findById(id);
    }

    // Add new job
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job create(@RequestBody Job entity) {
        return service.create(entity);
    }


    }