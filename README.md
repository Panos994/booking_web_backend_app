# booking_web_backend_app

A simple **Booking system backend** built with **Spring Boot**, focused on managing bookings between **customers** and **providers** that offer different **services**.


## Tech Stack
- Java + Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA / Hibernate
- Spring Security (optionally with JWT)
- Validation (Jakarta Validation)
- Database: PostgreSQL or MySQL (configurable)

## Domain Overview
- **Customers**: users who create bookings
- **Providers**: users/companies who offer services
- **Services**: offerings (e.g., cleaning, hair salon, repairs, etc.)
- **Bookings**: reservation records linking customer + provider + service + time slot

## Core Features (high-level)
- Customers / Providers management (CRUD)
- Services catalog per provider (CRUD)
- Create booking requests for a selected service & time slot
- Booking lifecycle (extendable): pending / confirmed / cancelled / completed
- Basic validations (e.g., required fields, date/time constraints)

## Getting Started
### Prerequisites
- Java 17+ (or the version defined in the project)
- Maven
- A running database (PostgreSQL/MySQL)

### Run
```bash
mvn spring-boot:run
```

## Configuration
Edit `application.properties` / `application.yml`:
- datasource URL/username/password
- server port
- (if enabled) JWT secret + expiration settings

## API
REST endpoints are exposed under `/api/...`.
Test with Postman / Insomnia.

## Notes / Future Improvements
- authentication + JWT (if not already enabled)
- availability management & conflict prevention (double-booking)
- provider working hours & time slots
- notifications (email/SMS)
- Swagger/OpenAPI documentation
