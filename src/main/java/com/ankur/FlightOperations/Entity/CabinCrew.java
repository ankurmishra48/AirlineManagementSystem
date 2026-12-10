
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "FlightCabinCrew")
@Table(name = "fo_cabin_crew")
@PrimaryKeyJoinColumn(name = "employee_id")
public class CabinCrew extends Employee {

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "fo_cabincrew_languages",
            joinColumns = @JoinColumn(name = "employee_id")
    )
    @Column(name = "language", nullable = false)
    private List<String> languages = new ArrayList<>();

    public CabinCrew() {
    }

    public CabinCrew(String name, String email,
                     String status, List<String> languages) {
        super(name, email, status);
        this.languages = languages;
    }

    public List<String> getLanguages() {
        return languages;
    }

    public void setLanguages(List<String> languages) {
        this.languages = languages;
    }
}
