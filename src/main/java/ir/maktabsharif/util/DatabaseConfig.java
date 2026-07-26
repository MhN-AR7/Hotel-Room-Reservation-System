package ir.maktabsharif.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DatabaseConfig {
    public static EntityManagerFactory getEMF() {
        return Persistence.createEntityManagerFactory("postgres-pu");
    }
}
