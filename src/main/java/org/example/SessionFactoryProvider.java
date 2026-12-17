package org.example;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SessionFactoryProvider {
    private final static SessionFactory sessionFactory =
            new Configuration().configure().buildSessionFactory();

    /** Constructor privado: esta clase no se instancia. */
    private SessionFactoryProvider() {}

    /**
     * Devuelve la {@link SessionFactory} única de la aplicación, creada a partir de la configuración de Hibernate.
     *
     * @return la {@link SessionFactory} compartida
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}