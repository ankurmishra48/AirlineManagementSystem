
package com.ankur.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("CARD")
public class CardPayment extends Payment {

    @Column(name = "card_last_four_digits", length = 4)
    private String cardLastFourDigits;

    public CardPayment() {

    }

    public CardPayment(BigDecimal amount, String status,LocalDateTime paidAt, Booking booking,String cardLastFourDigits) {
        super(amount, status, paidAt, booking);
        this.cardLastFourDigits = cardLastFourDigits;
    }

    public String getCardLastFourDigits() {
        return cardLastFourDigits;
    }

    public void setCardLastFourDigits(String cardLastFourDigits) {
        this.cardLastFourDigits = cardLastFourDigits;
    }
}
