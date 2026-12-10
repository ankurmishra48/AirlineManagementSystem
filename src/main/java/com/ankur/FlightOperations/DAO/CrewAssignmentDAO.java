package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.CrewAssignment;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class CrewAssignmentDAO {
    public void saveAssignment(CrewAssignment assignment) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(assignment);
            transaction.commit();
            System.out.println("Crew Assignment saved successfully!");

        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public CrewAssignment getAssignmentById(Long id) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(CrewAssignment.class, id);
        } finally {
            em.close();
        }
    }
    public List<CrewAssignment> getAllAssignments() {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT c FROM FlightCrewAssignment c",
                    CrewAssignment.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateAssignment(CrewAssignment assignment) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(assignment);
            transaction.commit();
            System.out.println("Crew Assignment updated successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public void deleteAssignment(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            CrewAssignment assignment =em.find(CrewAssignment.class, id);
            if (assignment != null) {
                em.remove(assignment);
                System.out.println("Crew Assignment deleted successfully!");
            } else {
                System.out.println("Crew Assignment not found!");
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
