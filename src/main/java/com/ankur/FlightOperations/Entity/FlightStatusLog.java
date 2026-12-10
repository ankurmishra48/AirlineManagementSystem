
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity(name = "FlightStatusLog")
@Table(name = "fo_flight_status_logs")
public class FlightStatusLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Long logId;

    @Column(nullable = false)
    private String status;

    private String remarks;

    @Column(name = "changed_at", nullable = false)
    private LocalDateTime changedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    public FlightStatusLog() {
    }

    public FlightStatusLog(String status, String remarks,
                           LocalDateTime changedAt) {
        this.status = status;
        this.remarks = remarks;
        this.changedAt = changedAt;
    }

    public Long getLogId() {
        return logId;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    @Override
    public String toString() {
        return "FlightStatusLog{" +
                "logId=" + logId +
                ", status='" + status + '\'' +
                ", remarks='" + remarks + '\'' +
                ", changedAt=" + changedAt +
                '}';
    }
}
