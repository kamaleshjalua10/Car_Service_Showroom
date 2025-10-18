# Car Management System - Spring Boot (Backend Only)

## Overview
This is a senior-level, production-structured **Spring Boot** backend project for managing cars in a real-world scenario.
It provides:
- CRUD for cars
- Pagination & sorting
- Filtering & search
- Validation and centralized error handling
- H2 in-memory DB for out-of-box run
- Sample data initialization

## Requirements
- Java 21 (or compatible JDK)
- Maven 3.8+

## Run
1. unzip the project
2. `mvn spring-boot:run` or build with `mvn clean package` and run the jar:
   `java -jar target/car-management-1.0.0.jar`
3. API server will run on `http://localhost:8080`

## API Highlights
- `POST /api/cars` -> create car
- `GET /api/cars` -> list cars with pagination, filtering and sorting
- `GET /api/cars/{id}` -> get single car
- `PUT /api/cars/{id}` -> update car
- `DELETE /api/cars/{id}` -> delete car
- `GET /api/cars/search?vin=...` -> search by VIN

See controllers for full query parameters.

## Switch to MySQL
Change `spring.datasource` properties in `application.yml` and add MySQL driver dependency.

## Notes
This project is intentionally focused on a clean service-repository-controller separation, DTO usage, validation, and good error handling for a senior-level baseline. You can extend it with security, caching, advanced specs, and CI/CD pipeline as needed.
