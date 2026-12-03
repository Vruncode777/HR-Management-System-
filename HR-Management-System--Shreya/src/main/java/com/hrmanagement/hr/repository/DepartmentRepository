
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, BigDecimal> {

    // Find departments by location
    List<Department> findByLocationId(
            BigDecimal locationId
    );

    // Find departments managed by an employee
    List<Department> findByManagerId(
            BigDecimal managerId
    );

    // Search department by name
    List<Department> findByDepartmentNameContainingIgnoreCase(
            String departmentName
    );
}
