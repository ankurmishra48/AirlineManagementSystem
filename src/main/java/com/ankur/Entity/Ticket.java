
package com.ankur.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private Long ticketId;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fare;

    @Column(nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "seat_id", nullable = false)
    private Seat seat;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "ticket_addon",
            joinColumns = @JoinColumn(name = "ticket_id"),
            inverseJoinColumns = @JoinColumn(name = "addon_id")
    )
    private Set<AddOn> addOns = new HashSet<>();

    public Ticket() {
    }

    public Ticket(BigDecimal fare, String status, Booking booking,Passenger passenger, Flight flight, Seat seat) {
        this.fare = fare;
        this.status = status;
        this.booking = booking;
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
    }
    public Long getTicketId() {
        return ticketId;
    }
    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }
    public BigDecimal getFare() {
        return fare;
    }
    public void setFare(BigDecimal fare) {
        this.fare = fare;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Booking getBooking() {
        return booking;
    }
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    public Passenger getPassenger() {
        return passenger;
    }
    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }
    public Flight getFlight() {
        return flight;
    }
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
    public Seat getSeat() {
        return seat;
    }
    public void setSeat(Seat seat) {
        this.seat = seat;
    }
    public Set<AddOn> getAddOns() {
        return addOns;
    }
    public void setAddOns(Set<AddOn> addOns) {
        this.addOns = addOns;
    }
    public void addAddOn(AddOn addOn) {
        addOns.add(addOn);
    }
    public void removeAddOn(AddOn addOn) {
        addOns.remove(addOn);
    }
    @Override
    public String toString() {
        return "Ticket{" +"ticketId=" + ticketId +", fare=" + fare +", status='" + status + '\'' +'}';
    }
}
