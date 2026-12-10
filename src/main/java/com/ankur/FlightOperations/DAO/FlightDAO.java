package com.ankur.FlightOperations.DAO;
import com.ankur.FlightOperations.Entity.Flight;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class FlightDAO {
    public void saveFlight(Flight flight) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(flight);
            tx.commit();
            System.out.println("Flight saved successfully!");
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    public Flight getFlightById(Long id) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Flight.class, id);
        } finally {
            em.close();
        }
    }

    public List<Flight> getAllFlightsWithDetails() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT f FROM OperationsFlight f " +
                            "JOIN FETCH f.origin " +
                            "JOIN FETCH f.destination " +
                            "JOIN FETCH f.aircraft " +
                            "JOIN FETCH f.departureGate",
                    Flight.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Flight> getAllFlights() {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT f FROM OperationsFlight f",
                    Flight.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public Flight getFlightByNumber(String flightNo) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT f FROM OperationsFlight f WHERE f.flightNo = :flightNo",
                            Flight.class
                    )
                    .setParameter("flightNo", flightNo)
                    .getSingleResult();

        } finally {
            em.close();
        }
    }

    public List<Flight> getFlightsByStatus(String status) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();

        try {
            return em.createQuery(
                            "SELECT f FROM OperationsFlight f WHERE f.status = :status",
                            Flight.class
                    )
                    .setParameter("status", status)
                    .getResultList();

        } finally {
            em.close();
        }
    }

    public void updateFlight(Flight flight) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.merge(flight);
            tx.commit();
            System.out.println("Flight updated successfully!");

        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();

        } finally {
            em.close();
        }
    }

    public void deleteFlight(Long id) {

        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Flight flight = em.find(Flight.class, id);
            if (flight != null) {
                em.remove(flight);
                System.out.println("Flight deleted successfully!");
            } else {
                System.out.println("Flight not found!");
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
