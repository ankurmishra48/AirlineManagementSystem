
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity(name = "OperationsFlight")
@Table(name = "fo_flights")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "flight_id")
    private Long flightId;

    @Column(name = "flight_no", nullable = false, unique = true)
    private String flightNo;

    @Column(name = "departure_time", nullable = false)
    private LocalDateTime departureTime;

    @Column(name = "arrival_time", nullable = false)
    private LocalDateTime arrivalTime;

    @Column(nullable = false)
    private String status;

    @Version
    private int version;

    // Origin Airport
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "origin_code", nullable = false)
    private Airport origin;

    // Destination Airport
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "destination_code", nullable = false)
    private Airport destination;

    // Aircraft
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_id", nullable = false)
    private Aircraft aircraft;

    // Departure Gate
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gate_id", nullable = false)
    private Gate departureGate;


    @OneToMany(
            mappedBy = "flight",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<CrewAssignment> crewAssignments = new ArrayList<>();

    public List<CrewAssignment> getCrewAssignments() {
        return crewAssignments;
    }

    public void addCrewAssignment(CrewAssignment assignment) {
        crewAssignments.add(assignment);
        assignment.setFlight(this);
    }

    public void removeCrewAssignment(CrewAssignment assignment) {
        crewAssignments.remove(assignment);
        assignment.setFlight(null);
    }

    @OneToMany(
            mappedBy = "flight",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            fetch = FetchType.LAZY
    )
    private List<FlightStatusLog> statusLogs = new ArrayList<>();

    public List<FlightStatusLog> getStatusLogs() {
        return statusLogs;
    }

    public void addStatusLog(FlightStatusLog log) {
        statusLogs.add(log);
        log.setFlight(this);
    }

    public Flight() {
    }

    public Flight(String flightNo,
                  LocalDateTime departureTime,
                  LocalDateTime arrivalTime,
                  String status,
                  Airport origin,
                  Airport destination,
                  Aircraft aircraft,
                  Gate departureGate) {

        this.flightNo = flightNo;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = status;
        this.origin = origin;
        this.destination = destination;
        this.aircraft = aircraft;
        this.departureGate = departureGate;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public String getFlightNo() {
        return flightNo;
    }

    public void setFlightNo(String flightNo) {
        this.flightNo = flightNo;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getVersion() {
        return version;
    }

    public Airport getOrigin() {
        return origin;
    }

    public void setOrigin(Airport origin) {
        this.origin = origin;
    }

    public Airport getDestination() {
        return destination;
    }

    public void setDestination(Airport destination) {
        this.destination = destination;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    public Gate getDepartureGate() {
        return departureGate;
    }

    public void setDepartureGate(Gate departureGate) {
        this.departureGate = departureGate;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightId=" + flightId +
                ", flightNo='" + flightNo + '\'' +
                ", departureTime=" + departureTime +
                ", arrivalTime=" + arrivalTime +
                ", status='" + status + '\'' +
                ", version=" + version +
                '}';
    }
}
