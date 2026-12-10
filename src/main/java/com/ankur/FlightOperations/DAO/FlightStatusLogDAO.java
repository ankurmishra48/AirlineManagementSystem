
package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.FlightStatusLog;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class FlightStatusLogDAO {
       public void saveStatusLog(FlightStatusLog log) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
             transaction.begin();
            em.persist(log);
           transaction.commit();
            System.out.println("Flight Status Log saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public FlightStatusLog getStatusLogById(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(FlightStatusLog.class, id);
        } finally {
            em.close();
        }
    }
    public List<FlightStatusLog> getAllStatusLogs() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT l FROM FlightStatusLog l",
                    FlightStatusLog.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
    public void deleteStatusLog(Long id) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            FlightStatusLog log =em.find(FlightStatusLog.class, id);
            if (log != null) {
                em.remove(log);
                System.out.println("Status Log deleted successfully!");
            } else {
                System.out.println("Status Log not found!");
            }
            transaction.commit();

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
