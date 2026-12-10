
package com.ankur.Service;

import com.ankur.Entity.Booking;
import com.ankur.Entity.CardPayment;
import com.ankur.Entity.UpiPayment;
import com.ankur.Entity.Payment;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import java.time.LocalDateTime;
public class PaymentService {
    public void processCardPayment(Long bookingId,String cardLastFourDigits) {
        processPayment(bookingId, cardLastFourDigits, "CARD");
    }
    public void processUpiPayment(Long bookingId,String upiId) {
        processPayment(bookingId, upiId, "UPI");
    }
    private void processPayment(Long bookingId,String paymentDetails,String paymentType) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = null;
        try {
            transaction = em.getTransaction();
            transaction.begin();
            Booking booking = em.createQuery(
                            "SELECT b FROM Booking b " +
                                    "LEFT JOIN FETCH b.payment " +
                                    "WHERE b.bookingId = :bookingId",
                            Booking.class
                    )
                    .setParameter("bookingId", bookingId)
                    .getSingleResult();
            if (booking == null) {
                throw new RuntimeException("Booking not found!");
            }
            if (!"PENDING".equals(booking.getStatus())) {
                throw new RuntimeException(
                        "Payment is allowed only for pending bookings!"
                );
            }
            if (booking.getPayment() != null) {
                throw new RuntimeException(
                        "Payment already exists for this booking!"
                );
            }
            if (booking.getTotalAmount() == null ||
                    booking.getTotalAmount().signum() <= 0) {

                throw new RuntimeException("Invalid booking amount!");
            }
            if (paymentDetails == null || paymentDetails.isBlank()) {
                throw new RuntimeException("Payment details are required!");
            }
            Payment payment;
            if ("CARD".equals(paymentType)) {
                CardPayment cardPayment = new CardPayment();
                cardPayment.setCardLastFourDigits(paymentDetails);
                payment = cardPayment;

            }
            else {

                UpiPayment upiPayment = new UpiPayment();
                upiPayment.setUpiId(paymentDetails);
                payment = upiPayment;
            }
            payment.setAmount(booking.getTotalAmount());
            payment.setStatus("SUCCESS");
            payment.setPaidAt(LocalDateTime.now());
            payment.setBooking(booking);
            booking.setStatus("CONFIRMED");
            booking.setPayment(payment);
            em.persist(payment);
            transaction.commit();
            System.out.println("\nPayment successful!");
            System.out.println("Payment ID: " + payment.getPaymentId());
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Payment Type: " + paymentType);
            System.out.println("Amount: " + payment.getAmount());
            System.out.println("Payment Status: " + payment.getStatus());
            System.out.println("Booking Status: " + booking.getStatus());
        } catch (NoResultException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println("Payment failed: Booking not found!");
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println("Payment failed: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}
