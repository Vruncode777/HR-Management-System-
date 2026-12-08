
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, BigDecimal> {

    // Find employees assigned to a particular job
    List<Employee> findByJobId(String jobId);

}
