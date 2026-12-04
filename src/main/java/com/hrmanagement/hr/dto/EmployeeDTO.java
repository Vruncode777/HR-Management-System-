package com.hrmanagement.hr.dto;

import java.math.BigDecimal;

public class EmployeeDTO {

    private String firstName;
    private String lastName;
    private String email;
    private String jobId;
    private BigDecimal departmentId;
    private BigDecimal managerId;

    public EmployeeDTO(String firstName, String lastName, String email,
                       String jobId, BigDecimal departmentId, BigDecimal managerId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.jobId = jobId;
        this.departmentId = departmentId;
        this.managerId = managerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getJobId() {
        return jobId;
    }

    public BigDecimal getDepartmentId() {
        return departmentId;
    }

    public BigDecimal getManagerId() {
        return managerId;
    }
}