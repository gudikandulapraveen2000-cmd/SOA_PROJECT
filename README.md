# PS024 – Automotive Fleet Maintenance & Service Operations Platform

A Spring Boot / Spring Cloud microservices starter project for DTI.

## Modules and ports

| Module | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service registration and discovery |
| API Gateway | 9000 | Single entry point and request routing |
| Auth Service | 8001 | Basic user record CRUD (not production authentication) |
| Booking Service | 8002 | Vehicle service booking CRUD |
| Record Service | 8003 | Maintenance record CRUD |
| Billing Service | 8004 | Invoice CRUD |

Each business service uses its own MySQL schema:
`authdb`, `bookingdb`, `recorddb`, `billingdb`.

## Requirements
- JDK 17
- Maven 3.8+
- MySQL 8+
- IDE such as IntelliJ IDEA or VS Code

## Before running
1. Start MySQL.
2. In each business service's `src/main/resources/application.yml`, change `spring.datasource.password` from `change_me` to your local MySQL password.
3. Ensure MySQL is available on `localhost:3306`.

## Run order
Open a terminal in the project root and run each command in a separate terminal:

```bash
mvn -pl eureka-server spring-boot:run
mvn -pl auth-service spring-boot:run
mvn -pl booking-service spring-boot:run
mvn -pl record-service spring-boot:run
mvn -pl billing-service spring-boot:run
mvn -pl api-gateway spring-boot:run
```

Eureka dashboard: http://localhost:8761  
Gateway: http://localhost:9000

## Example API requests (through gateway)

```http
POST http://localhost:9000/api/bookings
Content-Type: application/json

{
  "vehicleNumber": "AP07AB1234",
  "customerName": "Sample Customer",
  "serviceDate": "2026-12-01",
  "status": "PENDING"
}
```

```http
GET http://localhost:9000/api/bookings
GET http://localhost:9000/api/records
GET http://localhost:9000/api/billing
GET http://localhost:9000/api/auth
```

## Important implementation notes
- This ZIP is a runnable starter scaffold, not a finished production application.
- Auth Service currently provides user CRUD only. It does not implement password hashing, JWT issuance, or role-based authorization.
- Booking, Record, and Billing services expose independent CRUD APIs. Cross-service business workflows (for example, automatically creating a maintenance record after a booking) still need to be implemented.
- Add validation, exception handling, tests, logging, API documentation, and secure secrets management before production use.
- Change database credentials before running. Do not commit real passwords to GitHub.
