
package com.ankur.DAO;

import com.ankur.Entity.Ticket;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class TicketDao {
     public boolean isSeatAlreadyBooked(Long flightId, Long seatId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            Long count = em.createQuery(
                            "SELECT COUNT(t) FROM Ticket t " +
                                    "WHERE t.flight.flightId = :flightId " +
                                    "AND t.seat.seatId = :seatId " +
                                    "AND t.status <> :cancelled",
                            Long.class
                    )
                    .setParameter("flightId", flightId)
                    .setParameter("seatId", seatId)
                    .setParameter("cancelled", "CANCELLED")
                    .getSingleResult();
            return count != null && count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }
    public void saveTicket(Ticket ticket) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(ticket);
            transaction.commit();
            System.out.println("Ticket saved successfully!");
        } catch (Exception e) {
            System.out.println("Error while saving ticket: "+ e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
    public Ticket getTicketById(Long ticketId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT DISTINCT t FROM Ticket t " +
                                    "JOIN FETCH t.booking " +
                                    "LEFT JOIN FETCH t.addOns " +
                                    "WHERE t.ticketId = :ticketId",
                            Ticket.class
                    )
                    .setParameter("ticketId", ticketId)
                    .getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public List<Ticket> getAllTickets() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT DISTINCT t FROM Ticket t " +
                            "JOIN FETCH t.booking " +
                            "JOIN FETCH t.passenger " +
                            "JOIN FETCH t.flight " +
                            "JOIN FETCH t.seat",
                    Ticket.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public List<Ticket> getTicketsByBookingId(Long bookingId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT DISTINCT t FROM Ticket t " +
                                    "JOIN FETCH t.passenger " +
                                    "JOIN FETCH t.flight " +
                                    "JOIN FETCH t.seat " +
                                    "LEFT JOIN FETCH t.addOns " +
                                    "WHERE t.booking.bookingId = :bookingId",
                            Ticket.class
                    )
                    .setParameter("bookingId", bookingId)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public void updateTicket(Ticket ticket) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(ticket);
            transaction.commit();
            System.out.println("Ticket updated successfully!");
        } catch (Exception e) {
            System.out.println("Error while updating ticket: "+ e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
    public void updateTicketStatus(Long ticketId, String status) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Ticket ticket = em.find(Ticket.class, ticketId);
            if (ticket != null) {
                ticket.setStatus(status);
                transaction.commit();
                System.out.println(
                        "Ticket status updated successfully!"
                );
            } else {
                transaction.rollback();

                System.out.println("Ticket not found!");
            }
        } catch (Exception e) {

            System.out.println("Error updating ticket status: "
                    + e.getMessage());

            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
    public void deleteTicket(Long ticketId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Ticket ticket = em.find(Ticket.class, ticketId);
            if (ticket != null) {
                em.remove(ticket);
                transaction.commit();
                System.out.println("Ticket deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Ticket not found!");
            }
        } catch (Exception e) {
            System.out.println("Error deleting ticket: " + e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }

        } finally {
            em.close();
        }
    }
}
