package com.abdallah.loanservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Loan Service application.
 * <p>
 * This class uses the {@code @SpringBootApplication} annotation to bootstrap
 * the Spring context, enabling auto-configuration and component scanning
 * for all classes within the {@code com.abdallah.loanservice} package.
 * </p>
 */
@SpringBootApplication
public class LoanServiceApplication {

    /**
     * Main method that triggers the Spring Boot application startup process.
     *
     * @param args Command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        SpringApplication.run(LoanServiceApplication.class, args);
    }
}