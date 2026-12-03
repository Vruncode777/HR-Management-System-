
package com.hrmanagement.hr.controller;

import com.hrmanagement.hr.entity.JobHistory;
import com.hrmanagement.hr.service.JobHistoryService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/job-history")
public class JobHistoryController {

    private final JobHistoryService service;

    public JobHistoryController(JobHistoryService service) {
        this.service = service;
    }

    // Get all job history records
    @GetMapping
    public List<JobHistory> findAll() {
        return service.findAll();
    }

    // Get job history by employee ID and start date
    @GetMapping("/{employeeId}/{startDate}")
    public JobHistory findById(
            @PathVariable BigDecimal employeeId,
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate) {

        return service.findById(employeeId, startDate);
    }

    // Add job history record
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobHistory create(@RequestBody JobHistory entity) {
        return service.create(entity);
    }
}

