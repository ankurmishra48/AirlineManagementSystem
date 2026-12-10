package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.Employee;
import com.ankur.FlightOperations.Entity.Pilot;
import com.ankur.FlightOperations.Entity.CabinCrew;
import com.ankur.FlightOperations.Entity.Engineer;
import com.ankur.FlightOperations.Entity.OfficeStaff;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class EmployeeDAO {
   public void saveEmployee(Employee employee) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
       try {
            tx.begin();
            em.persist(employee);
            tx.commit();
            System.out.println("Employee saved successfully!");

        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public Employee getEmployeeById(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Employee.class, id);

        } finally {
            em.close();
        }
    }
    public List<Employee> getAllEmployees() {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM FlightEmployee e", Employee.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
    public List<Pilot> getAllPilots() {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                    "SELECT p FROM FlightPilot p", Pilot.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public List<CabinCrew> getAllCabinCrew() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT c FROM FlightCabinCrew c", CabinCrew.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
    public List<Engineer> getAllEngineers() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT e FROM FlightEngineer e", Engineer.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public List<OfficeStaff> getAllOfficeStaff() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT o FROM FlightOfficeStaff o", OfficeStaff.class
            ).getResultList();
        } finally {
            em.close();
        }
    }
    public void updateEmployee(Employee employee) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(employee);
            tx.commit();
            System.out.println("Employee updated successfully!");
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();

        } finally {
            em.close();
        }
    }
    public void deleteEmployee(Long id) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Employee employee = em.find(Employee.class, id);
            if (employee != null) {
                em.remove(employee);
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Employee not found!");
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
