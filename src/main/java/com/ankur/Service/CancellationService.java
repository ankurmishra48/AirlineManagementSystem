package com.ankur.Service;
import com.ankur.Entity.Booking;
import com.ankur.Entity.Ticket;
import com.ankur.Entity.Payment;
import com.ankur.Entity.AddOn;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.math.BigDecimal;
import java.util.List;
public class CancellationService {
    public void cancelTicket(Long ticketId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = null;
        try {
            transaction = em.getTransaction();
            transaction.begin();
            Ticket ticket = em.createQuery("SELECT DISTINCT t FROM Ticket t " +
                                    "JOIN FETCH t.booking " +
                                    "LEFT JOIN FETCH t.addOns " +
                                    "WHERE t.ticketId = :ticketId",
                            Ticket.class
                    )
                    .setParameter("ticketId", ticketId)
                    .getSingleResult();
            if (ticket == null) {
                throw new RuntimeException("Ticket not found!");
            }
            if ("CANCELLED".equals(ticket.getStatus())) {
                throw new RuntimeException(
                        "Ticket is already cancelled!"
                );
            }
            Booking booking = ticket.getBooking();
            booking = em.createQuery(
                            "SELECT b FROM Booking b " +
                                    "LEFT JOIN FETCH b.payment " +
                                    "WHERE b.bookingId = :bookingId",
                            Booking.class
                    )
                    .setParameter("bookingId", booking.getBookingId())
                    .getSingleResult();
            if (booking == null) {
                throw new RuntimeException("Booking not found!");
            }
            ticket.setStatus("CANCELLED");
            List<Ticket> tickets = em.createQuery(
                            "SELECT DISTINCT t FROM Ticket t " +
                                    "LEFT JOIN FETCH t.addOns " +
                                    "WHERE t.booking.bookingId = :bookingId",
                            Ticket.class
                    )
                    .setParameter("bookingId", booking.getBookingId())
                    .getResultList();
            BigDecimal remainingAmount = BigDecimal.ZERO;
            boolean allCancelled = true;
            for (Ticket t : tickets) {
                if (!"CANCELLED".equals(t.getStatus())) {
                    allCancelled = false;
                    remainingAmount =
                            remainingAmount.add(t.getFare());
                    for (AddOn addOn : t.getAddOns()) {
                        remainingAmount =
                                remainingAmount.add(addOn.getPrice());
                    }
                }
            }
            booking.setTotalAmount(remainingAmount);
            Payment payment = booking.getPayment();
            if (allCancelled) {
                booking.setStatus("CANCELLED");
                if (payment != null &&
                        "SUCCESS".equals(payment.getStatus())) {
                    payment.setStatus("REFUND_PENDING");
                }
            } else {
                if (payment != null &&
                        "SUCCESS".equals(payment.getStatus())) {
                    payment.setStatus("PARTIAL_REFUND_PENDING");
                }
            }
            transaction.commit();
            System.out.println("\nTicket cancelled successfully!");
            System.out.println("Ticket ID: " + ticketId);
            System.out.println("Booking ID: " + booking.getBookingId());
            System.out.println("Remaining Amount: " + remainingAmount);
            System.out.println("Booking Status: " + booking.getStatus());
            if (payment != null) {
                System.out.println(
                        "Payment Status: " + payment.getStatus()
                );
            }
        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println(
                    "Cancellation failed: " + e.getMessage()
            );
        } finally {
            em.close();
        }
    }
}
