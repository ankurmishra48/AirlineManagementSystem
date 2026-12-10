package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.Airport;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class AirportDAO {
    public void saveAirport(Airport airport) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(airport);
            tx.commit();
            System.out.println("Airport saved successfully!");
       } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Airport getAirportByCode(String code) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Airport.class, code);
        } finally {
            em.close();
        }
    }
    public List<Airport> getAllAirports() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM FlightAirport a",
                    Airport.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateAirport(Airport airport) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(airport);
            tx.commit();
            System.out.println("Airport updated successfully!");

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteAirport(String code) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Airport airport = em.find(Airport.class, code);
            if (airport != null) {
                em.remove(airport);
                System.out.println("Airport deleted successfully!");
            } else {
                System.out.println("Airport not found!");
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
