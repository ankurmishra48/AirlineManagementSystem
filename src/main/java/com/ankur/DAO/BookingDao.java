
package com.ankur.DAO;

import com.ankur.Entity.Booking;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class BookingDao {
    public void saveBooking(Booking booking) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(booking);
            transaction.commit();
            System.out.println("Booking saved successfully!");
        } catch (Exception e) {
            System.out.println("Error while saving booking: "+ e.getMessage());
            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            em.close();
        }
    }
    public Booking getBookingById(Long bookingId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Booking.class, bookingId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public Booking getBookingByPnr(String pnr) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT b FROM Booking b WHERE b.pnr = :pnr",Booking.class).setParameter("pnr", pnr).getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
     public List<Booking> getAllBookings() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT b FROM Booking b",Booking.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public void updateBooking(Booking booking) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(booking);
            transaction.commit();
            System.out.println("Booking updated successfully!");
        } catch (Exception e) {
            System.out.println("Error while updating booking: "+ e.getMessage());
            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            em.close();
        }
    }
   public void deleteBooking(Long bookingId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Booking booking = em.find(Booking.class, bookingId);
            if (booking != null) {
                em.remove(booking);
                transaction.commit();
                System.out.println("Booking deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Booking not found!");
            }
        } catch (Exception e) {
            System.out.println("Error while deleting booking: "
                    + e.getMessage());
            if (transaction.isActive()) {
                transaction.rollback();
            }
        } finally {
            em.close();
        }
    }
}
