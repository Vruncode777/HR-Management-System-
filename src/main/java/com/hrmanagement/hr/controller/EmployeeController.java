package com.hrmanagement.hr.controller;

import com.hrmanagement.hr.entity.Employee;
import com.hrmanagement.hr.service.EmployeeService;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Get all employees
    @GetMapping
    public List<Employee> findAll() {
        return service.findAll();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee findById(@PathVariable BigDecimal id) {
        return service.findById(id);
    }

    // Add new employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody Employee entity) {
        return service.create(entity);
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee update(
            @PathVariable BigDecimal id,
            @RequestBody Employee entity) {
        return service.update(id, entity);
    }

    @RestController
    @RequestMapping("/api/departments")
    public static class DepartmentController {

        private final DepartmentService service;

        public DepartmentController(DepartmentService service) {
            this.service = service;
        }

        // Get all departments
        @GetMapping
        public List<DepartmentDTO> findAll() {
            return service.findAll();
        }

        // Get department by ID
        @GetMapping("/{id}")
        public DepartmentDTO findById(@PathVariable BigDecimal id) {
            return service.findById(id);
        }

        // Add new department
        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public DepartmentDTO create(@RequestBody Department entity) {
            return service.create(entity);
        }
    }
}