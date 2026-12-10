
package com.ankur.DAO;

import com.ankur.Entity.Passenger;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
public class PassengerDao {

    public void savePassenger(Passenger passenger) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(passenger);
            transaction.commit();
            System.out.println("Passenger saved successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    public Passenger getPassengerById(Long passengerId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory()
                .createEntityManager();
        try {
            return em.find(Passenger.class, passengerId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public List<Passenger> getAllPassengers() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery("SELECT p FROM Passenger p",Passenger.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public Passenger getPassengerByPassportNo(String passportNo) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Passenger p " +
                                    "WHERE p.passportNo = :passportNo",
                            Passenger.class
                    )
                    .setParameter("passportNo", passportNo)
                    .getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
    public void updatePassenger(Passenger passenger) {
        EntityManager em = HibernateUtil.getEntityManagerFactory()
                .createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(passenger);
            transaction.commit();
            System.out.println("Passenger updated successfully!");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void deletePassenger(Long passengerId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Passenger passenger = em.find(Passenger.class, passengerId
            );

            if (passenger != null) {

                em.remove(passenger);

                transaction.commit();

                System.out.println("Passenger deleted successfully!");

            } else {

                transaction.rollback();

                System.out.println("Passenger not found!");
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
