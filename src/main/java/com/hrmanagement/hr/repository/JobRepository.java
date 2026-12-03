
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface JobRepository
        extends JpaRepository<Job, String> {

    // Search jobs by title
    List<Job> findByJobTitleContainingIgnoreCase(
            String jobTitle
    );

    // Jobs within minimum salary
    List<Job> findByMinSalaryGreaterThanEqual(
            BigDecimal salary
    );

    // Jobs within maximum salary
    List<Job> findByMaxSalaryLessThanEqual(
            BigDecimal salary
    );

    // Search by salary range
    List<Job> findByMinSalaryLessThanEqualAndMaxSalaryGreaterThanEqual(
            BigDecimal salary,
            BigDecimal salary2
    );
}
