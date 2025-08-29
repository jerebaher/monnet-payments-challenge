# Digital Art Gallery API

A RESTful API for managing digital artworks and artists using Spring Boot 3, Java 17, MySQL, and Docker.

## Tech Stack

- **Java 17** with **Spring Boot 3.2.0**
- **MySQL 8.0** with **Spring Data JPA**
- **Docker & Docker Compose**
- **Swagger/OpenAPI 3** for API documentation

## Quick Start

**Prerequisites**: Docker and Docker Compose installed

```bash
# Start the application
./start.sh
```

The API will be running at:
- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html

```bash
# Stop the application
./stop.sh
```

### Test the API
```bash
curl http://localhost:8080/api/artists
curl http://localhost:8080/api/artworks
```

## Documentation

- [**API Documentation**](docs/api.md) - Endpoints, examples, and testing
- [**Architecture**](docs/architecture.md) - System design and patterns

## Development

### Testing
```bash
./mvnw test
```

### Building
```bash
./mvnw clean package
```