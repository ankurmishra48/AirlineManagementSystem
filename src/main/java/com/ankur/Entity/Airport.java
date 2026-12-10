
package com.ankur.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "airports")
public class Airport {

    @Id
    @Column(name = "airport_code", length = 10)
    private String airportCode;

    @Column(name = "airport_name", nullable = false)
    private String airportName;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String country;
    @OneToMany(mappedBy = "sourceAirport",fetch = FetchType.LAZY)
    private List<Flight> originFlights = new ArrayList<>();

    @OneToMany(mappedBy = "destinationAirport",fetch = FetchType.LAZY)
    private List<Flight> destinationFlights = new ArrayList<>();

    public Airport() {
    }
    public List<Flight> getOriginFlights() {
        return originFlights;
    }

    public void setOriginFlights(List<Flight> originFlights) {
        this.originFlights = originFlights;
    }

    public List<Flight> getDestinationFlights() {
        return destinationFlights;
    }

    public void setDestinationFlights(List<Flight> destinationFlights) {
        this.destinationFlights = destinationFlights;
    }
    public void addOriginFlight(Flight flight) {
        originFlights.add(flight);
        flight.setSourceAirport(this);
    }

    public void addDestinationFlight(Flight flight) {
        destinationFlights.add(flight);
        flight.setDestinationAirport(this);
    }

    public Airport(String airportCode, String airportName,
                   String city, String country) {
        this.airportCode = airportCode;
        this.airportName = airportName;
        this.city = city;
        this.country = country;
    }


    public String getAirportCode() {
        return airportCode;
    }

    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Airport{" +"airportCode='" + airportCode + '\'' +", airportName='" + airportName + '\'' + ", city='" + city + '\'' +", country='" + country + '\'' +'}';
    }
}
