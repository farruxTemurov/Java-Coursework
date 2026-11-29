# Products REST API (Spring Boot)

A backend RESTful web service built with Spring Boot for managing `Product` resources, developed as part of 3rd Semester Java Programming coursework at Vistula University.
## How It Works

Every HTTP request follows a strict unidirectional flow across four layers so that web handling, business rules, and database logic remain decoupled:

1. **API Layer (`ProductController`):** Receives incoming HTTP requests at `/api/v1/products` and deserializes JSON bodies into request DTOs (`ProductRequest` / `UpdateProductRequest`).
2. **Service Layer (`ProductService`):** Executes business logic, validates whether a product exists, and coordinates mapping and persistence.
3. **Support Layer (`ProductMapper`):** Converts incoming DTOs into `Product` domain entities before saving, and converts saved entities back into `ProductResponse` DTOs before returning.
4. **Persistence Layer (`ProductRepository` & H2):** Uses Spring Data JPA to execute SQL queries against the in-memory H2 database (`products` table).
5. **Exception Handling (`ProductExceptionAdvisor`):** Intercepts `ProductNotFoundException` via `@ControllerAdvice` and returns a clean `404 Not Found` JSON payload (`ErrorMessageResponse`) instead of a raw stack trace.
## Tech Stack

- **Java 17** & **Spring Boot 3**
- **Spring Web** — REST controllers and JSON serialization
- **Spring Data JPA & Hibernate** — Object-Relational Mapping (ORM) and data persistence
- **H2 Database** — In-memory relational database for development and testing
- **SpringDoc OpenAPI (Swagger UI)** — Interactive API documentation and testing
- **Maven** — Dependency management and build tool

## Project Architecture

The application follows a layered domain-driven package structure under `com.tf.restapispring`:

```text
src/main/java/com/tf/restapispring/
├── RestApiPr2Application.java          # Entry point with @OpenAPIDefinition
├── product/
│   ├── api/
│   │   ├── request/
│   │   │   ├── ProductRequest.java       # DTO for creating products
│   │   │   └── UpdateProductRequest.java # DTO for updating products
│   │   ├── response/
│   │   │   └── ProductResponse.java      # Outgoing product DTO
│   │   └── ProductController.java        # REST endpoints (/api/v1/products)
│   ├── domain/
│   │   └── Product.java                  # JPA @Entity mapped to 'products' table
│   ├── repository/
│   │   └── ProductRepository.java        # JpaRepository<Product, Long>
│   ├── service/
│   │   └── ProductService.java           # Business logic layer
│   └── support/
│       ├── ProductMapper.java            # Entity <-> DTO converter
│       └── exception/
│           ├── ProductNotFoundException.java
│           ├── ProductExceptionSupplier.java
│           └── ProductExceptionAdvisor.java # @ControllerAdvice (404 handler)
└── shared/
    └── api/
        └── response/
            └── ErrorMessageResponse.java # Standardized error payload
```
## How to Run & Test
- Start the application:
```text
./mvnw spring-boot:run
```

- Swagger UI (Interactive Docs):
Open ```http://localhost:8080/swagger-ui/index.html``` in your browser to test all endpoints.