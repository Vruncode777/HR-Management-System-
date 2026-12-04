
package com.hrmanagement.hr.dto;

import java.math.BigDecimal;

public class DepartmentDTO {

    private String departmentName;
    private BigDecimal managerId;
    private BigDecimal locationId;

    public DepartmentDTO() {
    }

    public DepartmentDTO(String departmentName,
                         BigDecimal managerId,
                         BigDecimal locationId) {
        this.departmentName = departmentName;
        this.managerId = managerId;
        this.locationId = locationId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public BigDecimal getManagerId() {
        return managerId;
    }

    public void setManagerId(BigDecimal managerId) {
        this.managerId = managerId;
    }

    public BigDecimal getLocationId() {
        return locationId;
    }

    public void setLocationId(BigDecimal locationId) {
        this.locationId = locationId;
    }
}
