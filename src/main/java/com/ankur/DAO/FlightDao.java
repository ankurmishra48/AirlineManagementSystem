
package com.ankur.DAO;

import com.ankur.Entity.Flight;
import com.ankur.Entity.FlightStatus;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class FlightDao {
    public void saveFlight(Flight flight) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(flight);
            transaction.commit();
            System.out.println("Flight saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Flight getFlightById(Long flightId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Flight.class, flightId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public List<Flight> getAllFlights() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT f FROM Flight f " +
                            "JOIN FETCH f.sourceAirport " +
                            "JOIN FETCH f.destinationAirport " +
                            "JOIN FETCH f.aircraft",
                    Flight.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }

    public List<Flight> searchFlights(String sourceCode,String destinationCode) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT f FROM Flight f " +
                                    "JOIN FETCH f.sourceAirport " +
                                    "JOIN FETCH f.destinationAirport " +
                                    "JOIN FETCH f.aircraft " +
                                    "WHERE f.sourceAirport.airportCode = :source " +
                                    "AND f.destinationAirport.airportCode = :destination " +
                                    "AND f.status = :status",
                            Flight.class
                    )
                    .setParameter("source", sourceCode)
                    .setParameter("destination", destinationCode)
                    .setParameter("status", FlightStatus.SCHEDULED)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public void updateFlightStatus(Long flightId, FlightStatus status) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Flight flight = em.find(Flight.class, flightId);
            if (flight != null) {
                flight.setStatus(status);
                transaction.commit();
                System.out.println("Flight status updated successfully!");
            } else {
                transaction.rollback();
                System.out.println("Flight not found!");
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
    public void updateFlight(Flight flight) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(flight);
            transaction.commit();
            System.out.println("Flight updated successfully");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public void deleteFlight(Long flightId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Flight flight = em.find(Flight.class, flightId);
            if (flight != null) {
                em.remove(flight);
                transaction.commit();
                System.out.println("Flight deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Flight not found!");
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
