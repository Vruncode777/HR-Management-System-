
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, BigDecimal> {

    // Search department by name
    List<Department> findByDepartmentName(String departmentName);

    // Search departments by manager
    List<Department> findByManagerId(BigDecimal managerId);

    // Search departments by location
    List<Department> findByLocationId(BigDecimal locationId);

    // Search department by name and location
    Optional<Department> findByDepartmentNameAndLocationId(
            String departmentName,
            BigDecimal locationId
    );

    // Departments without manager
    List<Department> findByManagerIdIsNull();

    // Departments without location
    List<Department> findByLocationIdIsNull();
}
//