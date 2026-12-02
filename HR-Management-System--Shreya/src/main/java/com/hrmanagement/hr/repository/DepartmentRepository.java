
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository
        extends JpaRepository<Department, Integer> {

    // Search departments by name
    List<Department> findByDepartmentNameContainingIgnoreCase(
            String departmentName);

    // Find departments by location ID
    List<Department> findByLocationId(Integer locationId);

    // Find departments by manager ID
    List<Department> findByManagerId(Integer managerId);

    // Check whether department name already exists
    boolean existsByDepartmentNameIgnoreCase(
            String departmentName);
}
