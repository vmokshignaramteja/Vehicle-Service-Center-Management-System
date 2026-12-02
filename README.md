# Vehicle Service Center Management System

A responsive vehicle service-center management application built with Java 17, Spring Boot, HTML, CSS and vanilla JavaScript. The backend owns the business rules and persists records to a local JSON data file.

## Features
- Customer and vehicle registration, editing, searching and deletion safeguards
- Service job creation, status updates and vehicle-wise service history
- Parts and labour charge entries with automatic totals
- Invoice generation with configurable GST and printable invoice view
- Dashboard totals and operational summaries derived from saved records
- Input validation, exception responses and JSON file persistence
- Privacy Policy and Terms & Conditions pages

## Requirements
- JDK 17 or newer
- Maven 3.8+

## Run
```bash
mvn spring-boot:run
```
Open http://localhost:8080.

Build an executable JAR:
```bash
mvn clean package
java -jar target/vehicle-service-center-1.0.0.jar
```

The application creates `data/store.json` on first run. Back up this file before moving or replacing the project. Do not edit it while the application is running.

## Java concepts demonstrated
- **OOP and encapsulation:** domain classes keep their data and behavior together.
- **Inheritance:** `Customer` extends `Person`; `PartCharge` and `LabourCharge` extend `Charge`.
- **Polymorphism:** charge subclasses implement their own descriptions and calculations and are stored as `List<Charge>`.
- **Collections:** maps index customers, vehicles, jobs and invoices; lists hold charge lines and service history.
- **Exception handling:** validation and domain exceptions are translated into useful HTTP responses.
- **File handling:** Jackson reads and writes the local JSON data store.
- **Date and Time API:** `LocalDate`, `LocalDateTime` and `DateTimeFormatter` track jobs and invoices.

## Main workflow
1. Add a customer.
2. Add a vehicle against that customer.
3. Create a service job for the vehicle.
4. Add part and labour lines.
5. Move the job through `RECEIVED`, `INSPECTION`, `IN_PROGRESS`, `READY` and `COMPLETED`.
6. Generate an invoice and open the vehicle history.

## API overview
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/dashboard` | Live dashboard summary |
| GET/POST | `/api/customers` | List / create customers |
| PUT/DELETE | `/api/customers/{id}` | Update / delete customer |
| GET/POST | `/api/vehicles` | List / create vehicles |
| GET | `/api/vehicles/{id}/history` | Vehicle service history |
| GET/POST | `/api/jobs` | List / create service jobs |
| GET | `/api/jobs/{id}` | Job details |
| PATCH | `/api/jobs/{id}/status` | Update status |
| POST | `/api/jobs/{id}/charges` | Add a part or labour charge |
| POST | `/api/jobs/{id}/invoice` | Generate invoice |
| GET | `/api/invoices/{id}` | Invoice details |

## Notes
- The initial database is empty. Dashboard counts and summaries are calculated from real records; no fake customer counts, reviews or revenue are preloaded.
- GST is set to 18% in the invoice service as a configurable demonstration default. Confirm the rate and tax treatment with your instructor before using it for real billing.
- This is an academic demonstration, not a payment gateway or legally certified invoicing product.
- Before public deployment, configure HTTPS, secure authentication/authorization, backups, environment-specific storage and a custom domain.
