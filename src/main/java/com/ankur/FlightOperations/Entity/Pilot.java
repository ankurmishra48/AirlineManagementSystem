
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.util.*;
@Entity(name = "FlightPilot")
@Table(name = "fo_pilots")
@PrimaryKeyJoinColumn(name = "employee_id")
public class Pilot extends Employee {

    @Column(name = "flying_hours", nullable = false)
    private double flyingHours;

    public Pilot() {
    }

    @OneToMany(
            mappedBy = "pilot",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<Licence> licences = new ArrayList<>();

    public List<Licence> getLicences() {
        return licences;
    }

    public void setLicences(List<Licence> licences) {
        this.licences = licences;
    }

    public void addLicence(Licence licence) {
        licences.add(licence);
        licence.setPilot(this);
    }

    public void removeLicence(Licence licence) {
        licences.remove(licence);
        licence.setPilot(null);
    }

    public Pilot(String name, String email,
                 String status, double flyingHours) {
        super(name, email, status);
        this.flyingHours = flyingHours;
    }

    public double getFlyingHours() {
        return flyingHours;
    }

    public void setFlyingHours(double flyingHours) {
        this.flyingHours = flyingHours;
    }

    @Override
    public String toString() {
        return "Pilot{" +
                "employeeId=" + getEmployeeId() +
                ", name='" + getName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", status='" + getStatus() + '\'' +
                ", flyingHours=" + flyingHours +
                '}';
    }
}
