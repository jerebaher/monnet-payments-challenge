# Architecture Documentation

## Overview

This application follows a **layered architecture** pattern with clear separation of concerns:

## Architectural Patterns
- **MVC (Model-View-Controller)**: Spring Boot REST controllers handle HTTP requests
- **Repository Pattern**: Data access abstraction with Spring Data JPA
- **DTO Pattern**: Data transfer objects for API communication
- **Domain-Driven Design**: Organized by business domains (Artist, Artwork)
- **Dependency Injection**: Spring's IoC container manages component lifecycle

## Core Components

### 1. Application Layer (`src/main/java/com/gallery/api/`)
- **Main Class**: `DigitalArtGalleryApplication.java` - Spring Boot application entry point

### 2. Configuration Layer (`config/`)
- **OpenApiConfig**: Swagger/OpenAPI 3 documentation configuration
- **Application Properties**: Database, JPA, and logging configuration via `application.yml`

### 3. Web Layer (`*/api/`)
- **ArtistController**: REST endpoints for artist management
- **ArtworkController**: REST endpoints for artwork management
- RESTful API design with proper HTTP methods and status codes

### 4. Service Layer (`*/service/`)
- **ArtistService**: Business logic for artist operations
- **ArtworkService**: Business logic for artwork operations
- Transaction management and business rule enforcement

### 5. Data Access Layer (`*/repository/`)
- **ArtistRepository**: Spring Data JPA repository for Artist entities
- **ArtworkRepository**: Spring Data JPA repository for Artwork entities
- Extends JpaRepository for CRUD operations

### 6. Domain Layer (`*/entity/`)
- **Artist**: JPA entity with validation annotations
- **Artwork**: JPA entity with relationships and constraints
- **One-to-Many**: Artist → Artworks relationship

### 7. Transfer Layer (`*/model/`)
- **ArtistDTO**: Data transfer object for Artist API responses
- **ArtworkDTO**: Data transfer object for Artwork API responses
- Separates internal domain models from API contracts

### 8. Exception Handling (`common/exception/`)
- **GlobalExceptionHandler**: Centralized exception handling with @ControllerAdvice
- **ResourceNotFoundException**: Custom exception for missing resources
- **ErrorResponse**: Standardized error response format

## Project Structure
```
src/main/java/com/gallery/api/
├── DigitalArtGalleryApplication.java    # Main application class
├── config/                              # Configuration classes
│   └── OpenApiConfig.java              # Swagger/OpenAPI setup
├── common/                              # Shared components
│   └── exception/                       # Global exception handling
├── artist/                              # Artist domain
│   ├── api/ArtistController.java       # REST endpoints
│   ├── entity/Artist.java              # JPA entity
│   ├── model/ArtistDTO.java            # Data transfer object
│   ├── repository/ArtistRepository.java # Data access
│   └── service/ArtistService.java      # Business logic
└── artwork/                             # Artwork domain
    ├── api/ArtworkController.java      # REST endpoints
    ├── entity/Artwork.java             # JPA entity
    ├── model/ArtworkDTO.java           # Data transfer object
    ├── repository/ArtworkRepository.java # Data access
    └── service/ArtworkService.java     # Business logic
```

## Technology Stack Integration
- **Spring Boot 3.2.0**: Application framework with auto-configuration
- **Spring Data JPA**: Data persistence with Hibernate ORM
- **Spring Web**: RESTful web services with embedded Tomcat
- **Bean Validation**: Request validation using JSR-303 annotations
- **MySQL 8.0**: Relational database with ACID compliance
- **SpringDoc OpenAPI 3**: API documentation generation
- **Docker**: Containerization with multi-service orchestration
- **Java 17**: Modern JDK with enhanced performance and features

## Database Design
- **Entity Relationships**: One-to-Many between Artist and Artwork
- **Constraints**: Unique email addresses, required fields validation
- **Indexing**: Primary keys and foreign key relationships
- **Data Types**: Appropriate column types (TEXT for descriptions, DECIMAL for prices)
- **Timestamps**: Automatic creation and update tracking for Artwork entities

## Security Considerations
- **Input Validation**: JSR-303 Bean Validation on all input fields
- **SQL Injection Prevention**: JPA/Hibernate parameterized queries
- **Error Handling**: No sensitive information in error responses
- **Database Isolation**: Containerized MySQL with custom network
- **CORS**: Spring Boot default CORS configuration