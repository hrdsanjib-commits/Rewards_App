package com.rewards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point for the Rewards service.
 */
@SpringBootApplication
public class RewardsApplication {

    /**
     * Start the Spring Boot application.
     * @param args runtime arguments
     */
    public static void main(String[] args) {
        
        SpringApplication.run(RewardsApplication.class, args);
    }
}
