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
## Application in Action

### 1. Create a Product (`POST /api/v1/products`)
Creating a new product returns HTTP `201 Created` with the generated ID.

![Create Product](./images/create-product.png)

### 2. Retrieve All Products (`GET /api/v1/products`)
Fetching all stored products returns a JSON array with HTTP `200 OK`.

![Get All Products](./images/get-all-products.png)

### 3. Retrieve Product by ID (`GET /api/v1/products/{id}`)
Querying a specific product by its ID returns its details (`200 OK`).

![Get Product By ID](./images/get-product-by-id.png)

### 4. Update an Existing Product (`PUT /api/v1/products/{id}`)
Updating a product's name persists the change and returns the updated object (`200 OK`).

![Update Product](./images/update-product.png)

### 5. Exception Handling (`404 Not Found`)
Requesting a non-existent product ID triggers `@ControllerAdvice` and returns a clean `404` error message.

![404 Not Found Error](./images/error-404-not-found.png)

### 6. In-Memory Database Verification (H2 Console)
Inspecting the `PRODUCTS` table in the H2 web console confirms records are persisted via Spring Data JPA.

![H2 Database Table](./images/h2-database.png)

## How to Run & Test
- Start the application:
```text
./mvnw spring-boot:run
```

- Swagger UI (Interactive Docs):
Open `http://localhost:8080/swagger-ui/index.html` in your browser to test all endpoints.