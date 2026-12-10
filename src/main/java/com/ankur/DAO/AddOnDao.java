
package com.ankur.DAO;

import com.ankur.Entity.AddOn;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class AddOnDao {
     public void saveAddOn(AddOn addOn) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(addOn);
            transaction.commit();
            System.out.println("AddOn saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println("Error saving AddOn: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    public AddOn getAddOnById(Long addOnId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(AddOn.class, addOnId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public List<AddOn> getAllAddOns() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT a FROM AddOn a",AddOn.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public void updateAddOn(AddOn addOn) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(addOn);
            transaction.commit();
            System.out.println("AddOn updated successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println("Error updating AddOn: " + e.getMessage());
        } finally {
            em.close();
        }
    }
    public void deleteAddOn(Long addOnId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            AddOn addOn = em.find(AddOn.class, addOnId);
            if (addOn != null) {
                em.remove(addOn);
                transaction.commit();
                System.out.println("AddOn deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("AddOn not found!");
            }
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            System.out.println("Error deleting AddOn: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}
