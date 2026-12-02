
package com.hrmanagement.hr.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PositiveOrZero;

public class DepartmentRequest {

    @NotNull(message = "Department ID is required")
    @PositiveOrZero(message = "Department ID cannot be negative")
    private Integer departmentId;

    @NotBlank(message = "Department name is required")
    @Size(max = 30, message = "Department name cannot exceed 30 characters")
    private String departmentName;

    @PositiveOrZero(message = "Manager ID cannot be negative")
    private Integer managerId;

    @PositiveOrZero(message = "Location ID cannot be negative")
    private Integer locationId;

    public DepartmentRequest() {
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public void setManagerId(Integer managerId) {
        this.managerId = managerId;
    }

    public Integer getLocationId() {
        return locationId;
    }

    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }
}
