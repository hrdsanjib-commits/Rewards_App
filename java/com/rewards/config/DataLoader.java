package com.rewards.config;

import com.rewards.model.Transaction;
import com.rewards.repository.InMemoryTransactionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Loads sample data into the in-memory repository at startup.
 */
@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(InMemoryTransactionRepository repo) {
        return args -> {
            // Sample data for 3 months and multiple customers
            // Customer A
            repo.save(new Transaction("CUST-A", LocalDate.of(2023, 11, 12), new BigDecimal("120.00")));
            repo.save(new Transaction("CUST-A", LocalDate.of(2023, 12, 3), new BigDecimal("75.50")));
            repo.save(new Transaction("CUST-A", LocalDate.of(2024, 1, 20), new BigDecimal("200.00")));

            // Customer B
            repo.save(new Transaction("CUST-B", LocalDate.of(2023, 11, 2), new BigDecimal("55.00")));
            repo.save(new Transaction("CUST-B", LocalDate.of(2023, 12, 12), new BigDecimal("101.00")));
            repo.save(new Transaction("CUST-B", LocalDate.of(2024, 1, 5), new BigDecimal("45.00")));

            // Customer C
            repo.save(new Transaction("CUST-C", LocalDate.of(2023, 12, 30), new BigDecimal("500.00")));
        };
    }
}
