
package com.hrmanagement.hr.service;

import com.hrmanagement.hr.entity.JobHistory;
import com.hrmanagement.hr.entity.JobHistoryId;
import com.hrmanagement.hr.exception.ResourceNotFoundException;
import com.hrmanagement.hr.repository.JobHistoryRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class JobHistoryService {

    private final JobHistoryRepository repository;

    public JobHistoryService(JobHistoryRepository repository) {
        this.repository = repository;
    }

    // Get all job history records
    public List<JobHistory> findAll() {
        return repository.findAll();
    }

    // Find job history by composite ID
    public JobHistory findById(BigDecimal employeeId, LocalDate startDate) {
        JobHistoryId key = new JobHistoryId(employeeId, startDate);

        return repository.findById(key)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "JobHistory",
                                employeeId + "/" + startDate));
    }

    // Add job history
    public JobHistory create(JobHistory entity) {

        if (entity.getEmployeeId() == null || entity.getStartDate() == null) {
            throw new IllegalArgumentException(
                    "employeeId and startDate are required");
        }

        if (entity.getEndDate() == null) {
            throw new IllegalArgumentException(
                    "endDate is required");
        }

        JobHistoryId key = new JobHistoryId(
                entity.getEmployeeId(),
                entity.getStartDate());

        if (repository.existsById(key)) {
            throw new IllegalArgumentException(
                    "Job history already exists for this employee and start date");
        }

        return repository.save(entity);
    }

    // Update job history
    public JobHistory update(
            BigDecimal employeeId,
            LocalDate startDate,
            JobHistory entity) {

        JobHistory existing = findById(employeeId, startDate);

        existing.setEndDate(entity.getEndDate());
        existing.setJobId(entity.getJobId());
        existing.setDepartmentId(entity.getDepartmentId());

        return repository.save(existing);
    }

    // Delete job history
    public void delete(BigDecimal employeeId, LocalDate startDate) {
        JobHistory existing = findById(employeeId, startDate);
        repository.delete(existing);
    }
}
