
package com.hrmanagement.hr.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmployeeJobHistoryDTO {

    private BigDecimal employeeId;
    private String firstName;
    private String lastName;
    private String jobId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal departmentId;

    public EmployeeJobHistoryDTO() {
    }

    public EmployeeJobHistoryDTO(
            BigDecimal employeeId,
            String firstName,
            String lastName,
            String jobId,
            LocalDate startDate,
            LocalDate endDate,
            BigDecimal departmentId) {

        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.jobId = jobId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.departmentId = departmentId;
    }

    public BigDecimal getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(BigDecimal employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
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

    public BigDecimal getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(BigDecimal departmentId) {
        this.departmentId = departmentId;
    }
}
