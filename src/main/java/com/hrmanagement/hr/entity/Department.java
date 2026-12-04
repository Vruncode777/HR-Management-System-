
package com.hrmanagement.hr.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @Column(name = "department_id", precision = 4, scale = 0)
    private BigDecimal departmentId;

    @Column(name = "department_name", nullable = false, length = 30)
    private String departmentName;

    @Column(name = "manager_id", precision = 6, scale = 0)
    private BigDecimal managerId;

    @Column(name = "location_id", precision = 4, scale = 0)
    private BigDecimal locationId;

    public Department() {
    }

    public BigDecimal getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(BigDecimal departmentId) {
        this.departmentId = departmentId;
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
