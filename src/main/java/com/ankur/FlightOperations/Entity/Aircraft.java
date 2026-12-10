
package com.ankur.FlightOperations.Entity;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
@Entity(name = "FlightAircraft")
@Table(
        name = "fo_aircrafts",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_aircraft_registration",
                        columnNames = "registration_no"
                )
        }
)
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aircraft_id")
    private Long aircraftId;

    @Column(name = "registration_no", nullable = false, unique = true)
    private String registrationNo;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private int capacity;

    @Column(nullable = false)
    private String status;

    public Aircraft() {
    }

    @OneToMany(
            mappedBy = "aircraft",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<MaintenanceRecord> maintenanceRecords = new ArrayList<>();

    public List<MaintenanceRecord> getMaintenanceRecords() {
        return maintenanceRecords;
    }

    public void addMaintenanceRecord(MaintenanceRecord record) {
        maintenanceRecords.add(record);
        record.setAircraft(this);
    }

    public void removeMaintenanceRecord(MaintenanceRecord record) {
        maintenanceRecords.remove(record);
    }

    public Aircraft(String registrationNo, String model,
                    int capacity, String status) {
        this.registrationNo = registrationNo;
        this.model = model;
        this.capacity = capacity;
        this.status = status;
    }

    public Long getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(Long aircraftId) {
        this.aircraftId = aircraftId;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Aircraft{" +
                "aircraftId=" + aircraftId +
                ", registrationNo='" + registrationNo + '\'' +
                ", model='" + model + '\'' +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                '}';
    }
}
