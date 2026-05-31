package com.abdallah.memberservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Member Service application.
 * <p>
 * This class configures and bootstraps the Spring Boot application context,
 * initializing the embedded server and scanning for managed components
 * within the {@code com.abdallah.memberservice} package.
 * </p>
 */
@SpringBootApplication
public class MemberServiceApplication {

    /**
     * The main method that initiates the Spring Boot application startup process.
     *
     * @param args Command-line arguments provided at runtime.
     */
    public static void main(String[] args) {
        SpringApplication.run(MemberServiceApplication.class, args);
    }

}