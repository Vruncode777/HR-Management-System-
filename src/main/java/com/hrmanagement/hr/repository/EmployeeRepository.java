package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, BigDecimal> {

    // Search employee
    List<Employee> findByFirstName(String firstName);

    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByPhoneNumber(String phoneNumber);

    // Department association
    List<Employee> findByDepartmentId(BigDecimal departmentId);

    // Job association
    List<Employee> findByJobId(String jobId);

    // Manager association
    List<Employee> findByManagerId(BigDecimal managerId);

    // Employees without commission
    List<Employee> findByCommissionPctIsNull();

    // Employees hired between dates
    List<Employee> findByHireDateBetween(
            LocalDate fromDate,
            LocalDate toDate
    );

    // Salary-related searches
    List<Employee> findBySalaryGreaterThanEqual(
            BigDecimal salary
    );

    List<Employee> findBySalaryLessThanEqual(
            BigDecimal salary
    );
}
