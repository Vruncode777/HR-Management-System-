package com.hrmanagement.hr.service;




import com.hrmanagement.hr.entity.Employee;
import com.hrmanagement.hr.exception.ResourceNotFoundException;
import com.hrmanagement.hr.repository.EmployeeRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Get all employees
    public List<Employee> findAll() {
        return repository.findAll();
    }

    // Find employee by ID
    public Employee findById(BigDecimal id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee", id));
    }

    // Add new employee
    public Employee create(Employee entity) {
        return repository.save(entity);
    }

    // Update employee
    public Employee update(BigDecimal id, Employee entity) {
        Employee existing = findById(id);

        existing.setFirstName(entity.getFirstName());
        existing.setLastName(entity.getLastName());
        existing.setEmail(entity.getEmail());
        existing.setPhoneNumber(entity.getPhoneNumber());
        existing.setHireDate(entity.getHireDate());
        existing.setJobId(entity.getJobId());
        existing.setSalary(entity.getSalary());
        existing.setCommissionPct(entity.getCommissionPct());
        existing.setManagerId(entity.getManagerId());
        existing.setDepartmentId(entity.getDepartmentId());

        return repository.save(existing);
    }

    // Delete employee
    public void delete(BigDecimal id) {
        Employee existing = findById(id);
        repository.delete(existing);
    }
}
