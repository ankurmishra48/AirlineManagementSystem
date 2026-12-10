package com.ankur.FlightOperations.Entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity(name = "FlightLicence")
@Table(name = "fo_licences")
public class Licence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "licence_id")
    private Long licenceId;

    @Column(name = "aircraft_model", nullable = false)
    private String aircraftModel;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pilot_id", nullable = false)
    private Pilot pilot;

    public Licence() {
    }

    public Licence(String aircraftModel, LocalDate expiryDate) {
        this.aircraftModel = aircraftModel;
        this.expiryDate = expiryDate;
    }

    public Long getLicenceId() {
        return licenceId;
    }

    public void setLicenceId(Long licenceId) {
        this.licenceId = licenceId;
    }

    public String getAircraftModel() {
        return aircraftModel;
    }

    public void setAircraftModel(String aircraftModel) {
        this.aircraftModel = aircraftModel;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public Pilot getPilot() {
        return pilot;
    }

    public void setPilot(Pilot pilot) {
        this.pilot = pilot;
    }

    @Override
    public String toString() {
        return "Licence{" +
                "licenceId=" + licenceId +
                ", aircraftModel='" + aircraftModel + '\'' +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
