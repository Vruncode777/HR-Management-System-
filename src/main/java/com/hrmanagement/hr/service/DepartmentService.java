
package com.hrmanagement.hr.service;

import com.hrmanagement.hr.dto.DepartmentDTO;
import com.hrmanagement.hr.entity.Department;
import com.hrmanagement.hr.exception.ResourceNotFoundException;
import com.hrmanagement.hr.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService(DepartmentRepository repository) {
        this.repository = repository;
    }

    // Convert Entity to DTO
    private DepartmentDTO convertToDTO(Department department) {
        return new DepartmentDTO(
                department.getDepartmentName(),
                department.getManagerId(),
                department.getLocationId()
        );
    }

    // Get all departments
    public List<DepartmentDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get department by ID
    public DepartmentDTO findById(BigDecimal id) {
        Department department = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department", id));

        return convertToDTO(department);
    }

    // Create department
    public DepartmentDTO create(Department entity) {
        Department saved = repository.save(entity);
        return convertToDTO(saved);
    }



    }

