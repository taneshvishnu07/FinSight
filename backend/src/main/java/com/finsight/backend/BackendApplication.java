package com.finsight.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the FinSight Spring Boot backend. It serves the REST API, the static web pages in
 * resources/static, and talks to the Python AI service.
 */
@SpringBootApplication
public class BackendApplication {

    /**
     * Starts the Spring Boot application (default port 8080).
     */
    public static void main(String[] args) {
        SpringApplication.run(
                BackendApplication.class,
                args
        );
    }
}
