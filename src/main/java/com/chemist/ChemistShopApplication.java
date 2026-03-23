package com.chemist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main Spring Boot Application class for Chemist Shop Management System.
 * This application manages medicine inventory with persistent H2 database storage.
 */
@SpringBootApplication
@EnableJpaAuditing
public class ChemistShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChemistShopApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("Chemist Shop Management System Started!");
        System.out.println("==============================================");
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("JDBC URL: jdbc:h2:file:./data/chemist-shop");
        System.out.println("Username: admin");
        System.out.println("Password: admin");
        System.out.println("==============================================\n");
    }
}