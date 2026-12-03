
package com.hrmanagement.hr.service;

import com.hrmanagement.hr.entity.Job;
import com.hrmanagement.hr.exception.ResourceNotFoundException;
import com.hrmanagement.hr.repository.JobRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository repository;

    public JobService(JobRepository repository) {
        this.repository = repository;
    }

    // Get all jobs
    public List<Job> findAll() {
        return repository.findAll();
    }

    // Find job by ID
    public Job findById(String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job", id));
    }

    // Add new job
    public Job create(Job entity) {
        return repository.save(entity);
    }

    // Update job
    public Job update(String id, Job entity) {
        Job existing = findById(id);

        existing.setJobTitle(entity.getJobTitle());
        existing.setMinSalary(entity.getMinSalary());
        existing.setMaxSalary(entity.getMaxSalary());

        return repository.save(existing);
    }

    // Delete job
    public void delete(String id) {
        Job existing = findById(id);
        repository.delete(existing);
    }
}
