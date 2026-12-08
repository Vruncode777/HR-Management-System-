package com.hrmanagement.hr.service;

import com.hrmanagement.hr.dto.EmployeeJobHistoryDTO;
import com.hrmanagement.hr.entity.Employee;
import com.hrmanagement.hr.entity.JobHistory;
import com.hrmanagement.hr.repository.EmployeeRepository;
import com.hrmanagement.hr.repository.JobHistoryRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmployeeJobHistoryService {

    private final EmployeeRepository employeeRepository;
    private final JobHistoryRepository jobHistoryRepository;

    public EmployeeJobHistoryService(
            EmployeeRepository employeeRepository,
            JobHistoryRepository jobHistoryRepository) {

        this.employeeRepository = employeeRepository;
        this.jobHistoryRepository = jobHistoryRepository;
    }

    public List<EmployeeJobHistoryDTO> getByEmployeeId(
            BigDecimal employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"));

        return jobHistoryRepository
                .findByEmployeeIdOrderByStartDateDesc(employeeId)
                .stream()
                .map(history -> convertToDTO(employee, history))
                .toList();
    }

    public List<EmployeeJobHistoryDTO> getAllAssociations() {

        List<JobHistory> histories = jobHistoryRepository.findAll();

        Map<BigDecimal, Employee> employeeMap =
                employeeRepository.findAll()
                        .stream()
                        .collect(Collectors.toMap(
                                Employee::getEmployeeId,
                                Function.identity()
                        ));

        return histories.stream()
                .map(history -> {

                    Employee employee =
                            employeeMap.get(history.getEmployeeId());

                    if (employee == null) {
                        throw new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Employee not found for job history");
                    }

                    return convertToDTO(employee, history);
                })
                .toList();
    }

    private EmployeeJobHistoryDTO convertToDTO(
            Employee employee,
            JobHistory history) {

        return new EmployeeJobHistoryDTO(
                employee.getEmployeeId(),
                employee.getFirstName(),
                employee.getLastName(),
                history.getJobId(),
                history.getStartDate(),
                history.getEndDate(),
                history.getDepartmentId()
        );
    }
}