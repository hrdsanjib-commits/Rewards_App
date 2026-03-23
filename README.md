# Rewards Program - Spring Boot

This project implements a rewards calculator for a retailer. It computes reward points per customer per month and the total points based on transaction history.

Main points:

- Implemented using Spring Boot (Java 17)
- REST endpoints to retrieve rewards per customer and for all customers
- In-memory transaction repository with sample data loaded at startup
- Unit and integration tests included
- JavaDocs present at class and method level

How to run locally

1. Build and run tests:

```powershell
mvn clean test
```

2. Run application:

```powershell
mvn spring-boot:run
```

3. API endpoints:

- GET /api/rewards - returns rewards for all customers
- GET /api/rewards/{customerId} - returns rewards for specified customer

Project structure

- `src/main/java/com/rewards` - main sources
  - `controller` - REST controllers
  - `service` - business logic
  - `model` - domain and DTO classes
  - `repository` - in-memory repository
  - `config` - data loader
  - `exception` - exception classes and handlers

- `src/test` - unit and integration tests

Notes and assumptions

- Months are computed dynamically from transaction dates using YearMonth (no hard-coded months).
- Dollar amounts are evaluated using whole dollar values (fractional cents are truncated using longValue()).
- Negative transaction amounts are treated as invalid and produce validation errors.
