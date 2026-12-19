package com.abdallah.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the API Gateway service.
 *
 * <p>This service acts as a single entry point for all client requests
 * and routes them to the appropriate microservices (Book, Member, Loan).</p>
 *
 * <p>It is built using Spring Cloud Gateway and runs as part of a
 * Dockerized microservices architecture.</p>
 *
 * Responsibilities:
 * <ul>
 *     <li>Route incoming HTTP requests to internal services</li>
 *     <li>Centralize access to microservices</li>
 *     <li>Provide a unified API interface for clients</li>
 * </ul>
 *
 * Example routes:
 * <ul>
 *     <li>/books/** → book-service</li>
 *     <li>/members/** → member-service</li>
 *     <li>/loans/** → loan-service</li>
 * </ul>
 *
 * @author Abdullah Ghunaim
 * @version 1.0
 */
@SpringBootApplication
public class ApiGatewayApplication {

    /**
     * Main entry point of the API Gateway application.
     *
     * @param args command line arguments passed during startup
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}
