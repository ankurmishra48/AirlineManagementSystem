
package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;

@Entity(name = "FlightGate")
@Table(name = "fo_gates")
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "gate_id")
    private Long gateId;

    @Column(name = "gate_no", nullable = false)
    private String gateNo;

    @Column(nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "airport_code", nullable = false)
    private Airport airport;

    public Gate() {
    }

    public Gate(String gateNo, String status) {
        this.gateNo = gateNo;
        this.status = status;
    }

    public Long getGateId() {
        return gateId;
    }

    public String getGateNo() {
        return gateNo;
    }

    public void setGateNo(String gateNo) {
        this.gateNo = gateNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Airport getAirport() {
        return airport;
    }

    public void setAirport(Airport airport) {
        this.airport = airport;
    }

    @Override
    public String toString() {
        return "Gate{" +
                "gateId=" + gateId +
                ", gateNo='" + gateNo + '\'' +
                ", status='" + status + '\'' +
                '}';
    }

}
