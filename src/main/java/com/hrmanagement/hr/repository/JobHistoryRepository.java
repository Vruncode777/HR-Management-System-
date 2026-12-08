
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

    List<JobHistory> findByEmployeeId(BigDecimal employeeId);

    List<JobHistory> findByEmployeeIdOrderByStartDateDesc(
            BigDecimal employeeId);

    List<JobHistory> findByDepartmentId(BigDecimal departmentId);

    List<JobHistory> findByJobId(String jobId);

    Optional<JobHistory> findByEmployeeIdAndStartDate(
            BigDecimal employeeId,
            LocalDate startDate);
}
