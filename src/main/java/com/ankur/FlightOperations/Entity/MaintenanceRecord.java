
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity(name = "FlightMaintenanceRecord")
@Table(name = "fo_maintenance_records")
public class MaintenanceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "maintenance_id")
    private Long maintenanceId;

    @Column(name = "maintenance_type", nullable = false)
    private String maintenanceType;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "maintenance_date", nullable = false)
    private LocalDate maintenanceDate;

    @Column(name = "next_maintenance_date")
    private LocalDate nextMaintenanceDate;

    @Column(nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_id", nullable = false)
    private Aircraft aircraft;
    public MaintenanceRecord() {
    }
    public MaintenanceRecord(String maintenanceType,
                             String description,
                             LocalDate maintenanceDate,
                             LocalDate nextMaintenanceDate,
                             String status) {
        this.maintenanceType = maintenanceType;
        this.description = description;
        this.maintenanceDate = maintenanceDate;
        this.nextMaintenanceDate = nextMaintenanceDate;
        this.status = status;
    }

    public Long getMaintenanceId() {
        return maintenanceId;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }


    public String getDescription() {
        return description;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    public LocalDate getNextMaintenanceDate() {
        return nextMaintenanceDate;
    }

    public String getMaintenanceType() {
        return maintenanceType;
    }

    public String getStatus() {
        return status;
    }
    @Override
    public String toString() {
        return "MaintenanceRecord{" +
                "maintenanceId=" + maintenanceId +
                ", maintenanceType='" + maintenanceType + '\'' +
                ", description='" + description + '\'' +
                ", maintenanceDate=" + maintenanceDate +
                ", nextMaintenanceDate=" + nextMaintenanceDate +
                ", status='" + status + '\'' +
                '}';
    }
}
