# Enterprise Inventory & Management System (Backend API)

A professional-grade RESTful API built with **Java 21** and **Spring Boot 3.4**. This project demonstrates a production-ready backend architecture featuring JWT security, relational database management, and comprehensive automated testing.

## Technical Highlights
- **Architecture:** Layered Architecture (Controller-Service-Repository) with DTO Pattern.
- **Security:** Stateless Authentication using **JWT (JSON Web Tokens)** & Spring Security.
- **Database:** **PostgreSQL** with Hibernate/JPA for persistence and transaction management.
- **Testing:** 100% logic coverage using **JUnit 5** and **Mockito** (Unit & Integration tests).
- **Documentation:** Interactive API docs via **Swagger UI / OpenAPI 3**.

## Tech Stack
- **Language:** Java 21 (LTS)
- **Framework:** Spring Boot 3.4
- **Security:** Spring Security & JJWT
- **Database:** PostgreSQL
- **Testing:** Mockito, JUnit 5, MockMvc
- **Build Tool:** Maven
- **Others:** Lombok, Jakarta Validation

## Key Features
- **Secure Auth:** User registration and login with BCrypt password encryption.
- **Inventory Engine:** Advanced stock management logic (Safe restock/reduction).
- **Relational Data:** Category-Product relationship with data integrity checks.
- **Global Error Handling:** Standardized JSON error responses for all exceptions.
- **Audit Ready:** Automatic tracking of `createdAt` and `updatedAt` for all entities.

## API Documentation
Once the app is running, access the interactive Swagger UI at:
`http://localhost:8080/swagger-ui/index.html`

## ⚙️ How to Run
1. Clone the repository.
2. Ensure you have **PostgreSQL** running and create a database named `inventory_db`.
3. Update `src/main/resources/application.properties` with your DB credentials.
4. Run `./mvnw spring-boot:run`.
