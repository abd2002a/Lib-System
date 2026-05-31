package com.abdallah.bookservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Book Service application.
 * <p>
 * The {@code @SpringBootApplication} annotation enables auto-configuration,
 * component scanning, and property support, effectively launching the
 * Spring Boot application context.
 * </p>
 */
@SpringBootApplication
public class BookServiceApplication {

    /**
     * The main method that bootstraps the Spring Boot application.
     *
     * @param args Command-line arguments passed during application startup.
     */
    public static void main(String[] args) {
        SpringApplication.run(BookServiceApplication.class, args);
    }
}