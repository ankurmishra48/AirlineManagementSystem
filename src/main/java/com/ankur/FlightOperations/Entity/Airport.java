
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "FlightAirport")
@Table(name = "fo_airports")
public class Airport {

    @Id
    @Column(name = "airport_code", length = 10)
    private String airportCode;

    @Column(nullable = false)
    private String name;

    @Embedded
    private Location location;

    @OneToMany(
            mappedBy = "airport",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<Gate> gates = new ArrayList<>();

    public Airport() {
    }

    public Airport(String airportCode, String name, Location location) {
        this.airportCode = airportCode;
        this.name = name;
        this.location = location;
    }

    public void addGate(Gate gate) {
        gates.add(gate);
        gate.setAirport(this);
    }

    public void removeGate(Gate gate) {
        gates.remove(gate);
        gate.setAirport(null);
    }

    public String getAirportCode() {
        return airportCode;
    }

    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public void setGates(List<Gate> gates) {
        this.gates = gates;
    }
}
