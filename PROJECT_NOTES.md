# Project notes for report and viva

## Problem
Manual service-center records can become fragmented across customer details, vehicle information, job progress, parts, labour and billing. This system connects those records through customer, vehicle, service job and invoice identifiers.

## Objectives
1. Maintain customer and vehicle records.
2. Record service requests and job status transitions.
3. Record parts and labour as separate charge types.
4. Calculate subtotal, demonstration tax and invoice total.
5. Retrieve service history by vehicle.
6. Demonstrate Java OOP, collections, exception handling, file I/O and Date/Time API.

## State transition
`RECEIVED → INSPECTION → IN_PROGRESS → READY → COMPLETED`
A job may also be marked `CANCELLED`. The application currently allows an operator to select any defined status; enforcing a stricter transition matrix is a recommended future enhancement.

## Architecture
Browser UI → REST API controller → ManagementService → JsonFileStore → `data/store.json`.
The service layer applies validation and business rules. The JSON store writes to a temporary file and replaces the data file to reduce the chance of partial writes.

## Main test cases
- Create a customer with required name and phone.
- Reject a vehicle if its customer does not exist.
- Reject duplicate vehicle registration.
- Reject a service job if its vehicle does not exist.
- Add part and labour charges and verify quantity × unit price.
- Reject negative prices and zero quantities.
- Generate an invoice only when charges exist.
- Verify repeat invoice generation returns the existing invoice.
- Retrieve a vehicle history and confirm only its jobs appear.
- Restart the application and confirm saved records remain available.

## Limitations and future scope
No authentication, multi-user concurrency coordination across multiple application instances, database server, payment gateway, email/SMS, inventory stock deduction or PDF invoice export. Future versions can add role-based access, database transactions, audit logs, inventory management, tax configuration and deployment behind HTTPS with a custom domain.
