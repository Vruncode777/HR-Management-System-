
package com.hrmanagement.hr.dto;

import java.math.BigDecimal;

public class LocationDepartmentDTO {

    private BigDecimal locationId;
    private String city;
    private String streetAddress;
    private String postalCode;
    private String stateProvince;

    private BigDecimal departmentId;
    private String departmentName;
    private BigDecimal managerId;

    public LocationDepartmentDTO() {
    }

    public LocationDepartmentDTO(
            BigDecimal locationId,
            String city,
            String streetAddress,
            String postalCode,
            String stateProvince,
            BigDecimal departmentId,
            String departmentName,
            BigDecimal managerId) {

        this.locationId = locationId;
        this.city = city;
        this.streetAddress = streetAddress;
        this.postalCode = postalCode;
        this.stateProvince = stateProvince;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.managerId = managerId;
    }

    public BigDecimal getLocationId() {
        return locationId;
    }

    public void setLocationId(BigDecimal locationId) {
        this.locationId = locationId;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getStateProvince() {
        return stateProvince;
    }

    public void setStateProvince(String stateProvince) {
        this.stateProvince = stateProvince;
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
}
