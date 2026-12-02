# First Spring MVC Web Application (Spring Boot)

A server-side web application built with Spring Boot and Thymeleaf, developed as part of 3rd Semester Java Programming coursework at Vistula University.

## How It Works

Every HTTP request follows the **Model-View-Controller (MVC)** pattern so routing, data passing, and HTML rendering remain cleanly separated:

1. **Controller Layer (`HelloController`):** Receives incoming HTTP `GET` requests from the browser at `/` and `/greeting`.
2. **Direct HTML Response (`@ResponseBody`):** For `/`, the controller bypasses view templates and returns a styled HTML greeting (`Hello, World!`) directly in the HTTP response body.
3. **Model Binding (`Model` & `@RequestParam`):** For `/greeting`, Spring extracts the optional `name` query parameter from the URL (defaulting to `"World"`) and attaches it to the `Model` object.
4. **View Rendering (`Thymeleaf` & `greeting.html`):** Spring resolves the returned `"greeting"` view name to `src/main/resources/templates/greeting.html`, injects the `name` variable into the HTML, and serves static assets from `src/main/resources/static/images/`.

## Tech Stack

- **Java 17** & **Spring Boot 3**
- **Spring Web (Spring MVC)** — Embedded Tomcat server, HTTP routing (`@Controller`, `@GetMapping`), and request parameter binding
- **Thymeleaf** — Server-side HTML template engine for dynamic web views
- **Lombok** — Boilerplate code reduction
- **Maven** — Dependency management and build tool

## Project Architecture

The application follows a standard Spring Boot MVC directory layout under `com.tf.first_spring_project`:

```text
src/
└── main/
    ├── java/com/tf/first_spring_project/
    │   ├── FirstSpringProjectApplication.java   # Application entry point
    │   └── controller/
    │       └── HelloController.java             # MVC endpoints (/ and /greeting)
    └── resources/
        ├── application.properties               # Application configuration
        ├── static/
        │   └── images/
        │       └── world.jpg                    # Static image asset
        └── templates/
            └── greeting.html                    # Thymeleaf HTML view template
```
## Application in Action

### 1. Root Greeting View (GET /)
Navigating to / returns a centered, styled greeting page directly from the controller (200 OK).

![Root Greeting](./images/root-greeting.png)

### 2. Dynamic Greeting View (GET /greeting?name=Vistula)
Navigating to /greeting passes the name query parameter into the Thymeleaf template, rendering a personalized greeting alongside the static image.

![Dynamic Greeting](./images/dynamic-greeting.png)

## How to Run & Test
- Start the application:
```text
./mvnw spring-boot:run
```
- Root View: Open `http://localhost:8080/` in your browser.

- Dynamic Greeting View: Open `http://localhost:8080/greeting?name=Vistula` in your browser.
