
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;

@Entity(name = "FlightOfficeStaff")
@Table(name = "fo_office_staff")
@PrimaryKeyJoinColumn(name = "employee_id")
public class OfficeStaff extends Employee {

    @Column(nullable = false)
    private String designation;

    public OfficeStaff() {
    }

    public OfficeStaff(String name, String email, String status,
                       String designation) {
        super(name, email, status);
        this.designation = designation;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "OfficeStaff{" +
                "employeeId=" + getEmployeeId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", designation='" + designation + '\'' +
                '}';
    }
}
