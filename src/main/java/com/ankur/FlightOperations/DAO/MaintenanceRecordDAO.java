
package com.ankur.FlightOperations.DAO;

import com.ankur.FlightOperations.Entity.MaintenanceRecord;
import com.ankur.Util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class MaintenanceRecordDAO {
    public void saveMaintenanceRecord(MaintenanceRecord record) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(record);
            transaction.commit();
            System.out.println("Maintenance Record saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    public MaintenanceRecord getMaintenanceRecordById(Long id) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(MaintenanceRecord.class, id);

        } finally {
            em.close();
        }
    }
    public List<MaintenanceRecord> getAllMaintenanceRecords() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT m FROM FlightMaintenanceRecord m",
                    MaintenanceRecord.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
    public void updateMaintenanceRecord(MaintenanceRecord record) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(record);
            transaction.commit();
            System.out.println("Maintenance Record updated successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public void deleteMaintenanceRecord(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            MaintenanceRecord record =em.find(MaintenanceRecord.class, id);
            if (record != null) {
                em.remove(record);
                System.out.println("Maintenance Record deleted successfully!");
            } else {
                System.out.println("Maintenance Record not found!");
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
