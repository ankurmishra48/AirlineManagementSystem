
package com.ankur.FlightOperations.DAO;

import com.ankur.FlightOperations.Entity.Training;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class TrainingDAO {

    public void saveTraining(Training training) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(training);
            tx.commit();

            System.out.println("Training saved successfully!");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Training getTrainingById(Long id) {

        EntityManager em = HibernateUtil
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.find(Training.class, id);
        } finally {
            em.close();
        }
    }

    public List<Training> getAllTrainings() {

        EntityManager em = HibernateUtil
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT t FROM FlightTraining t",
                    Training.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateTraining(Training training) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(training);
            tx.commit();
            System.out.println("Training updated successfully!");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteTraining(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Training training = em.find(Training.class, id);
            if (training != null) {
                em.remove(training);
                System.out.println("Training deleted successfully!");
            } else {
                System.out.println("Training not found!");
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
