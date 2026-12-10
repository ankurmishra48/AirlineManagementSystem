package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.Gate;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class GateDAO {
   public void saveGate(Gate gate) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(gate);
            tx.commit();
            System.out.println("Gate saved successfully!");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Gate getGateById(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Gate.class, id);
        } finally {
            em.close();
        }
    }
    public List<Gate> getAllGates() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT g FROM FlightGate g",
                    Gate.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateGate(Gate gate) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(gate);
            tx.commit();
            System.out.println("Gate updated successfully!");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteGate(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Gate gate = em.find(Gate.class, id);
            if (gate != null) {
                em.remove(gate);
                System.out.println("Gate deleted successfully!");
            } else {
                System.out.println("Gate not found!");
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
