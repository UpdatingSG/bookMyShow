# BookMyShow - Spring Boot Application

A Spring Boot application for the BookMyShow system.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Project Structure

```
BookMyShow/
├── src/
│   ├── main/
│   │   ├── java/com/bookmyshow/
│   │   │   ├── BookMyShowApplication.java (Main application class)
│   │   │   ├── controller/  (REST controllers)
│   │   │   ├── service/     (Business logic)
│   │   │   ├── model/       (Entity classes)
│   │   │   └── repository/  (Data access layer)
│   │   └── resources/
│   │       └── application.properties (Configuration)
│   └── test/
│       └── java/com/bookmyshow/
│           └── BookMyShowApplicationTests.java
└── pom.xml (Maven configuration)
```

## Key Dependencies

- **Spring Boot Web**: For building REST APIs
- **Spring Boot Data JPA**: For database operations
- **H2 Database**: In-memory database for development
- **Lombok**: To reduce boilerplate code
- **Spring Boot DevTools**: For hot reload during development

## Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Using Java

```bash
mvn clean package
java -jar target/bookmyshow-1.0.0.jar
```

## Accessing the Application

- **Application URL**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:bookmyshow`
  - Username: `sa`
  - Password: (leave empty)

## Configuration

Key configurations in `application.properties`:
- Server runs on port 8080
- H2 in-memory database
- JPA auto-DDL enabled
- SQL logging enabled for debugging

## Next Steps

1. Create entity classes in the `model` package
2. Create repository interfaces in the `repository` package
3. Implement business logic in the `service` package
4. Create REST endpoints in the `controller` package

