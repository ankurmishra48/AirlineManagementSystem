
package com.ankur.Util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class HibernateUtil {

    private static final EntityManagerFactory factory;

    static {
        try {
            factory = Persistence.createEntityManagerFactory("airlinePU");

            System.out.println("EntityManagerFactory created successfully!");

        } catch (Exception e) {

            System.out.println("EntityManagerFactory creation failed!");

            e.printStackTrace();

            throw new ExceptionInInitializerError(e);
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return factory;
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}


