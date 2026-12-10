
package com.ankur.DAO;

import com.ankur.Entity.Payment;
import com.ankur.Util.HibernateUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class PaymentDao {
    public void savePayment(Payment payment) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(payment);
            transaction.commit();
            System.out.println("Payment saved successfully!");
        } catch (Exception e) {
            System.out.println("Error saving payment: " + e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
     public Payment getPaymentById(Long paymentId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.find(Payment.class, paymentId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }
     public List<Payment> getAllPayments() {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                    "SELECT p FROM Payment p",
                    Payment.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        } finally {
            em.close();
        }
    }
    public Payment getPaymentByBookingId(Long bookingId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        try {
            return em.createQuery(
                            "SELECT p FROM Payment p " +
                                    "WHERE p.booking.bookingId = :bookingId",
                            Payment.class
                    )
                    .setParameter("bookingId", bookingId)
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
    public void updatePayment(Payment payment) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.merge(payment);
            transaction.commit();
            System.out.println("Payment updated successfully!");
        } catch (Exception e) {
            System.out.println("Error updating payment: "+ e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
    public void updatePaymentStatus(Long paymentId, String status) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Payment payment = em.find(Payment.class, paymentId);
            if (payment != null) {
                payment.setStatus(status);
                transaction.commit();
                System.out.println(
                        "Payment status updated successfully!"
                );
            } else {
                transaction.rollback();
                System.out.println("Payment not found!");
            }
        } catch (Exception e) {
            System.out.println("Error updating payment status: "
                    + e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
     public void deletePayment(Long paymentId) {
        EntityManager em = HibernateUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            Payment payment = em.find(Payment.class, paymentId);
            if (payment != null) {
                em.remove(payment);
                transaction.commit();
                System.out.println("Payment deleted successfully!");
            } else {
                transaction.rollback();
                System.out.println("Payment not found!");
            }
        } catch (Exception e) {
            System.out.println("Error deleting payment: "
                    + e.getMessage());
            if (transaction.isActive()) {
                try {
                    transaction.rollback();
                } catch (Exception ex) {
                    System.out.println("Rollback failed: "
                            + ex.getMessage());
                }
            }
        } finally {
            em.close();
        }
    }
}
