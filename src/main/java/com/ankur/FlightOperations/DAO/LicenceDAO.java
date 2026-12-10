
package com.ankur.FlightOperations.DAO;

import com.ankur.FlightOperations.Entity.Licence;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class LicenceDAO {
    public void saveLicence(Licence licence) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(licence);
            tx.commit();
            System.out.println("Licence saved successfully!");

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    public Licence getLicenceById(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Licence.class, id);
        } finally {
            em.close();
        }
    }
    public List<Licence> getAllLicences() {
       EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT l FROM FlightLicence l",
                    Licence.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
    public void updateLicence(Licence licence) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(licence);
            tx.commit();
            System.out.println("Licence updated successfully!");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public void deleteLicence(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Licence licence = em.find(Licence.class, id);
            if (licence != null) {
                em.remove(licence);
                System.out.println("Licence deleted successfully!");
            } else {
                System.out.println("Licence not found!");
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
