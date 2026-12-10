
package com.ankur.Entity;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
@Entity
@Table(name = "aircrafts")
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aircraft_id")
    private Long aircraftId;

    @Column(name = "model_name", nullable = false)
    private String modelName;

    @Column(nullable = false)
    private String manufacturer;

    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;

    @Column(name = "total_capacity", nullable = false)
    private int totalCapacity;

    public Aircraft() {
    }

    @OneToMany(mappedBy = "aircraft",fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Seat> seats = new ArrayList<>();

    @OneToMany(mappedBy = "aircraft",fetch = FetchType.LAZY)
    private List<Flight> flights = new ArrayList<>();


    public List<Flight> getFlights() {
        return flights;
    }

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }
    public void addFlight(Flight flight) {
        flights.add(flight);
        flight.setAircraft(this);
    }

    public void removeFlight(Flight flight) {
        flights.remove(flight);
        flight.setAircraft(null);
    }
    public List<Seat> getSeats() {
        return seats;
    }


    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
        seat.setAircraft(this);
    }

    public void removeSeat(Seat seat) {
        seats.remove(seat);
        seat.setAircraft(null);
    }

    public Aircraft(String modelName, String manufacturer,
                    String registrationNumber, int totalCapacity) {
        this.modelName = modelName;
        this.manufacturer = manufacturer;
        this.registrationNumber = registrationNumber;
        this.totalCapacity = totalCapacity;
    }

    public Long getAircraftId() {
        return aircraftId;
    }

    public void setAircraftId(Long aircraftId) {
        this.aircraftId = aircraftId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    @Override
    public String toString() {
        return "Aircraft{" +"aircraftId=" + aircraftId +", modelName='" + modelName + '\'' +", manufacturer='" + manufacturer + '\'' +", registrationNumber='" + registrationNumber + '\'' +", totalCapacity=" + totalCapacity +'}';
    }
}
