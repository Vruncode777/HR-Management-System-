
package com.hrmanagement.hr.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class JobHistory {

    private BigDecimal employeeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String jobId;
    private BigDecimal departmentId;

    // Default constructor
    public JobHistory() {
    }

    // Parameterized constructor
    public JobHistory(BigDecimal employeeId,
                         LocalDate startDate,
                         LocalDate endDate,
                         String jobId,
                         BigDecimal departmentId) {
        this.employeeId = employeeId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.jobId = jobId;
        this.departmentId = departmentId;
    }

    // Getters and Setters
    public BigDecimal getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(BigDecimal employeeId) {
        this.employeeId = employeeId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public BigDecimal getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(BigDecimal departmentId) {
        this.departmentId = departmentId;
    }
}