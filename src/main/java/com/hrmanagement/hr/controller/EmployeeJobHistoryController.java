
package com.hrmanagement.hr.controller;

import com.hrmanagement.hr.dto.EmployeeJobHistoryDTO;
import com.hrmanagement.hr.service.EmployeeJobHistoryService;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employee-job-history")
public class EmployeeJobHistoryController {

    private final EmployeeJobHistoryService service;

    public EmployeeJobHistoryController(
            EmployeeJobHistoryService service) {
        this.service = service;
    }

    // GET: All Job History records
    @GetMapping
    public List<EmployeeJobHistoryDTO> getAllAssociations() {
        return service.getAllAssociations();
    }

    // GET: Job History by Employee ID
    @GetMapping("/employee/{employeeId}")
    public List<EmployeeJobHistoryDTO> getByEmployee(
            @PathVariable BigDecimal employeeId) {

        return service.getByEmployeeId(employeeId);
    }
}
