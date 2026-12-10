
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;

@Entity(name = "FlightEngineer")
@Table(name = "fo_engineers")
@PrimaryKeyJoinColumn(name = "employee_id")
public class Engineer extends Employee {

    @Column(name = "certification_no", nullable = false, unique = true)
    private String certificationNo;

    public Engineer() {
    }

    public Engineer(String name, String email, String status,
                    String certificationNo) {
        super(name, email, status);
        this.certificationNo = certificationNo;
    }

    public String getCertificationNo() {
        return certificationNo;
    }

    public void setCertificationNo(String certificationNo) {
        this.certificationNo = certificationNo;
    }

    @Override
    public String toString() {
        return "Engineer{" +
                "employeeId=" + getEmployeeId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", certificationNo='" + certificationNo + '\'' +
                '}';
    }
}
