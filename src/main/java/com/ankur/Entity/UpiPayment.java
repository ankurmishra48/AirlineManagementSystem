
package com.ankur.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("UPI")
public class UpiPayment extends Payment {

    @Column(name = "upi_id")
    private String upiId;
    public UpiPayment(BigDecimal amount, String status,LocalDateTime paidAt, Booking booking,String upiId) {
        super(amount, status, paidAt, booking);
        this.upiId = upiId;
    }

    public UpiPayment() {

    }
        public String getUpiId() {
        return upiId;
    }
    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }
}
