package com.klef.fsad.exam;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil
 * ─────────────
 * Singleton helper that builds and caches the Hibernate SessionFactory.
 * Call HibernateUtil.getSessionFactory() anywhere you need a Session.
 *
 * Package: com.klef.fsad.exam
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // Private constructor – utility class, no instantiation needed
    private HibernateUtil() {}

    /**
     * Returns the singleton SessionFactory.
     * Builds it on the first call by reading hibernate.cfg.xml from the classpath.
     */
    public static synchronized SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                sessionFactory = new Configuration()
                        .configure("hibernate.cfg.xml")   // reads src/main/resources/hibernate.cfg.xml
                        .buildSessionFactory();
                System.out.println("✔  SessionFactory created successfully.");
            } catch (Exception e) {
                System.err.println("✘  Failed to create SessionFactory: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }
        return sessionFactory;
    }

    /** Closes the SessionFactory (call on application shutdown). */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("✔  SessionFactory closed.");
        }
    }
}
