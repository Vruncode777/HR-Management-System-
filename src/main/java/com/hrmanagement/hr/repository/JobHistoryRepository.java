
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.JobHistory;
import com.hrmanagement.hr.entity.JobHistoryId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface JobHistoryRepository
        extends JpaRepository<JobHistory, JobHistoryId> {

    // Employee job history
    List<JobHistory> findByEmployeeId(
            BigDecimal employeeId
    );

    // Employee job history in descending date order
    List<JobHistory> findByEmployeeIdOrderByStartDateDesc(
            BigDecimal employeeId
    );

    // Search history by department
    List<JobHistory> findByDepartmentId(
            BigDecimal departmentId
    );

    // Search history by job
    List<JobHistory> findByJobId(String jobId);

    // Search using employee and start date
    Optional<JobHistory> findByEmployeeIdAndStartDate(
            BigDecimal employeeId,
            LocalDate startDate
    );

    // History between dates
    List<JobHistory> findByStartDateBetween(
            LocalDate fromDate,
            LocalDate toDate
    );
}
