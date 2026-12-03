
package com.hrmanagement.hr.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class JobHistoryId implements Serializable {

    private BigDecimal employeeId;

    private LocalDate startDate;

    public JobHistoryId() {
    }

    public JobHistoryId(BigDecimal employeeId, LocalDate startDate) {
        this.employeeId = employeeId;
        this.startDate = startDate;
    }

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

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof JobHistoryId)) {
            return false;
        }

        JobHistoryId that = (JobHistoryId) object;

        return Objects.equals(employeeId, that.employeeId)
                && Objects.equals(startDate, that.startDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeId, startDate);
    }
}

