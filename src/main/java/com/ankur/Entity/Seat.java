
package com.ankur.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Long seatId;

    @Column(name = "seat_no", nullable = false)
    private String seatNo;

    @Column(name = "cabin_class", nullable = false)
    private String cabinClass;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aircraft_id", nullable = false)
    private Aircraft aircraft;

    public Seat() {

    }
     public Seat(String seatNo, String cabinClass, Aircraft aircraft) {
        this.seatNo = seatNo;
        this.cabinClass = cabinClass;
        this.aircraft = aircraft;
    }

    public Long getSeatId() {
        return seatId;
    }

    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }

    public String getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public String getCabinClass() {
        return cabinClass;
    }

    public void setCabinClass(String cabinClass) {
        this.cabinClass = cabinClass;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    @Override
    public String toString() {
        return "Seat{" +"seatId=" + seatId +", seatNo='" + seatNo + '\'' +", cabinClass='" + cabinClass + '\'' +'}';
    }
}
