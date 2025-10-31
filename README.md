# Leandrov Interview Application

## Overview
This is a Spring Boot application designed for technical interviews, focusing on CRUD operations for a "Fruit" entity. It demonstrates best practices in REST API design, validation, error handling, and integration with Thymeleaf for web views.

## Features
- **RESTful API for Fruits**:
  - Create, read, update, and delete fruits.
  - Pagination support for listing fruits.
  - Input validation using annotations (`@NotBlank`, `@Min`, `@DecimalMin`, custom enum validation).
  - HATEOAS support in responses.
- **Error Handling**:
  - Global exception handling with custom error responses (`ApiError`, `ErrorsWrapper`).
  - Handles validation errors, not found errors, and database connection issues.
- **Web Interface**:
  - Thymeleaf-based home page displaying a welcome message and available endpoints.
- **DTOs and Data Layer**:
  - DTOs for request and response bodies.
  - JPA entity for Fruit with fields: id, name, price, quantity, available, brand.
- **Custom Enum Validation**:
  - Ensures that the brand parameter matches a valid value from the `BrandEnum`.
- **Testing**:
  - Unit and integration tests for controllers and services using JUnit 5, Mockito, and MockMvc.

## Architecture
- **Controller Layer**:
  - `FruitController`: Handles REST endpoints for fruit operations under `/api/fruits`.
  - `HomeController`: Handles the home page and welcome message at `/` and `/api/home/welcome`.
- **Service Layer**:
  - `FruitService`: Interface for fruit business logic.
  - `HomeService`: Provides welcome message and endpoint details.
- **Repository Layer**:
  - `FruitRepository`: JPA repository for Fruit entity, with case-insensitive queries and filtering by availability.
- **DTOs**:
  - `NewFruitBody`, `UpdateFruitBody`: For creating and updating fruits.
  - `DataResponseDTO`, `DataListResponseDTO`: For API responses.
- **Validation**:
  - Uses Jakarta Bean Validation for input constraints.
  - Custom annotation for enum validation (e.g., for brand).
- **Error Handling**:
  - `RestErrorHandler`: Global exception handler using `@RestControllerAdvice` for consistent error responses.
- **View Layer**:
  - Thymeleaf templates in `src/main/resources/templates`, including `home.html` for the main page.

## Technical Details
- **Main Class**:
  - `LeandrovApplication.java` (Spring Boot entry point).
- **Entity**:
  - `Fruit.java`: JPA entity with fields for id, name, price, quantity, available, and brand (enum).
- **Validation**:
  - Example: `@Min(value = 1, message = "Quantity must be one or more")` on quantity fields.
  - Custom enum validation for brand using a dedicated annotation and validator.
- **Error Handling**:
  - Returns structured JSON errors for API clients, including validation and not found errors.
- **Thymeleaf**:
  - Home page at `/` and `/api/home/welcome`, rendering a welcome message and a list of available endpoints.
- **Testing**:
  - Unit tests for services and controllers using JUnit 5 and Mockito.
  - Controller tests use MockMvc for HTTP request simulation.

## How to Run
1. Ensure you have Java and Maven installed.
2. Build the project:
   ```
   mvnw clean install
   ```
3. Run the application:
   ```
   mvnw spring-boot:run
   ```
4. Access the API at `http://localhost:8080/api/fruits` and the home page at `http://localhost:8080/`.

## Endpoints
- `GET /api/fruits`: List all fruits (paginated).
- `GET /api/fruits/{id}`: Get a fruit by ID.
- `GET /api/fruits/brand/{brand}`: Get fruits by brand (case-insensitive, only available fruits).
- `POST /api/fruits`: Create a new fruit.
- `PUT /api/fruits/{id}`: Update a fruit.
- `DELETE /api/fruits/{id}`: Delete a fruit.
- `GET /api/home/welcome` or `/`: Welcome page (Thymeleaf).

## Dependencies
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database (for development, in-memory)
- Lombok
- Thymeleaf
- JUnit 5
- Mockito

## Project Structure
- `src/main/java/its/interview/leandrov/`:
  - `controller/` (REST and web controllers)
  - `service/` (business logic)
  - `repository/` (data access)
  - `dto/` (data transfer objects)
  - `exceptions/` (custom exceptions)
  - `constants/` (enums and constants)
  - `mapper/` (MapStruct mappers)
  - `validation/` (custom validators)
- `src/main/resources/templates/`: Thymeleaf HTML templates
- `src/test/java/its/interview/leandrov/`: Unit and integration tests

## Postman Collection
A Postman collection is included in the project root. You can import it into Postman to easily test all API endpoints and see example requests and responses.

## Aditional suggestion
- "If you had more time, how would you improve or extend the architecture?"  
  - R: "Implement caching, enhance security with JWT or OAuth2, add more comprehensive logging, and improve test coverage."
- "What practices would you apply for production-readiness?" 
  - R: "Implement caching, monitoring, and logging solutions; use a robust database; ensure security best practices."
- "How would you design the same system for cloud-native environments?" 
  - R: "Use containerization (Docker), orchestration (Kubernetes), and managed services for databases and caching. Implement CI/CD pipelines for automated deployments."
---
