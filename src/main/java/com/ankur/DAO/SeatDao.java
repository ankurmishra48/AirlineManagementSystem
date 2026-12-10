
package com.ankur.DAO;

import com.ankur.Entity.Seat;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class SeatDao {
    public void saveSeat(Seat seat) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(seat);
            transaction.commit();
            System.out.println("Seat saved successfully!");
        } catch (Exception e) {
            System.out.println("Error while saving seat: "+ e.getMessage());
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
    public Seat getSeatById(Long seatId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Seat.class, seatId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    public List<Seat> getAllSeats() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT s FROM Seat s JOIN FETCH s.aircraft",
                    Seat.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public List<Seat> getSeatsByAircraftId(Long aircraftId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory()
                .createEntityManager();
        try {
            return em.createQuery(
                            "SELECT s FROM Seat s " +
                                    "JOIN FETCH s.aircraft a " +
                                    "WHERE a.aircraftId = :aircraftId",
                            Seat.class
                    )
                    .setParameter("aircraftId", aircraftId)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();

        } finally {
            em.close();
        }
    }
    public void updateSeat(Seat seat) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(seat);
            transaction.commit();
            System.out.println("Seat updated successfully!");
        } catch (Exception e) {
            System.out.println("Error while updating seat: "+ e.getMessage());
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
    public void deleteSeat(Long seatId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Seat seat = em.find(Seat.class, seatId);
            if (seat != null) {
                em.remove(seat);
                transaction.commit();
                System.out.println("Seat deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Seat not found!");
            }
        } catch (Exception e) {
            System.out.println("Error while deleting seat: "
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
}
