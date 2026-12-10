package com.ankur.DAO;
import com.ankur.Entity.Aircraft;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class AircraftDao {
     public void saveAircraft(Aircraft aircraft) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(aircraft);
            transaction.commit();
            System.out.println("Aircraft saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Aircraft getAircraftById(Long aircraftId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Aircraft.class, aircraftId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            em.close();
        }
    }
    public List<Aircraft> getAllAircraft() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT a FROM Aircraft a",Aircraft.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public Aircraft getAircraftByRegistrationNumber(String registrationNumber) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT a FROM Aircraft a WHERE a.registrationNumber = :registrationNumber",Aircraft.class)
                    .setParameter("registrationNumber", registrationNumber)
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
        public void updateAircraft(Aircraft aircraft) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(aircraft);
            transaction.commit();
            System.out.println("Aircraft updated successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteAircraft(Long aircraftId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Aircraft aircraft = em.find(Aircraft.class, aircraftId);
            if (aircraft != null) {
                em.remove(aircraft);
                transaction.commit();
                System.out.println("Aircraft deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Aircraft not found!");
            }
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
