
package com.ankur.FlightOperations.DAO;

import com.ankur.FlightOperations.Entity.Aircraft;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class AircraftDAO {

    public void saveAircraft(Aircraft aircraft) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(aircraft);
            tx.commit();
            System.out.println("Aircraft saved successfully!");
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Aircraft getAircraftById(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Aircraft.class, id);
        } finally {
            em.close();
        }
    }
    public List<Aircraft> getAllAircraft() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM FlightAircraft a", Aircraft.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateAircraft(Aircraft aircraft) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(aircraft);
            tx.commit();
            System.out.println("Aircraft updated successfully!");
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteAircraft(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Aircraft aircraft = em.find(Aircraft.class, id);
            if (aircraft != null) {
                em.remove(aircraft);
                System.out.println("Aircraft deleted successfully!");
            } else {
                System.out.println("Aircraft not found!");
            }

            tx.commit();

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
