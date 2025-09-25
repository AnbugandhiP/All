package com.example.resources;

import org.hibernate.SessionFactory;
import com.codahale.metrics.health.HealthCheck;

public class DatabaseHealthCheck extends HealthCheck {
    private final SessionFactory sessionFactory;

    public DatabaseHealthCheck(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    protected Result check() throws Exception {
        try {
            // Using try-with-resources to ensure session is closed
            sessionFactory.inTransaction(session -> {
                session.createNativeQuery("SELECT 1", Integer.class)
                        .getSingleResult();
            });
            return Result.healthy();
        } catch (Exception e) {
            return Result.unhealthy("Cannot connect to database: " + e.getMessage());
        }
    }
}