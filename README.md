# 🏥 MediSinc API — Booking & Appointment Management System

![Java 17](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?style=for-the-badge&logo=springboot)
![OpenAPI 3.0](https://img.shields.io/badge/Swagger-OpenAPI_3.0-6BA539?style=for-the-badge&logo=swagger)
![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)

**MediSinc API** is a robust, high-performance, and concurrent Backend solution designed for real-time medical appointment management and scheduling. It natively prevents double-booking issues (*race conditions*) using pessimistic locking at the database level.

---

##Key Features

* **Advanced Concurrency Control:** Implements `PESSIMISTIC_WRITE` locking to prevent duplicate slot bookings during simultaneous user requests.
* **Clean Architecture & DTOs:** Strict separation of concerns (Controller, Service, Repository, DTOs, Exception Handlers).
* **Interactive Documentation:** Fully exposed API endpoints under the OpenAPI 3.0 specification accessible via **Swagger UI**.
* **Global Exception Handling:** Standardized and user-friendly HTTP error responses (`400 Bad Request`, `404 Not Found`, `409 Conflict`).
* **Database Integration:** Pre-configured for seamless development with H2 In-Memory Database and compatible with PostgreSQL/MySQL production setups.

---

## 🛠️ Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 3.x
* **Persistence:** Spring Data JPA / Hibernate
* **Database:** H2 Database (In-Memory)
* **Documentation:** Springdoc OpenAPI UI (Swagger 3)
* **Build Tool:** Apache Maven
* **Utilities:** Lombok

---

##API Documentation (Endpoints)

| HTTP Method | Endpoint | Description | Success Response |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/appointments` | Book a new medical appointment with concurrency checks. | `201 Created` |
| `GET` | `/api/v1/appointments/{id}` | Retrieve details for a specific appointment by ID. | `200 OK` |
| `GET` | `/api/v1/appointments/specialist/{specialistId}` | Get appointment schedule for a specialist. | `200 OK` |
| `GET` | `/api/v1/appointments/client/{clientId}` | Get all appointments booked by a client. | `200 OK` |
| `PATCH` | `/api/v1/appointments/{id}/cancel` | Cancel an appointment and free up the specialist's schedule. | `200 OK` |

---

## API Preview (Swagger UI)

Once the application is running, you can access the interactive Swagger documentation at:

**`http://localhost:8080/swagger-ui.html`**

![MediSinc Swagger UI](https://raw.githubusercontent.com/YOUR_USERNAME/YOUR_REPOSITORY/main/docs/swagger-preview.png)
*(Note: Replace the image URL above with the path to your uploaded screenshot)*

---

## Getting Started & Local Setup

### Prerequisites
* **Java JDK 17** or higher installed.
* **Apache Maven 3.8+** configured.
* An IDE such as **IntelliJ IDEA** or **Eclipse**.

### Running the Application:

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/your-username/medisinc-appointments-api.git](https://github.com/your-username/medisinc-appointments-api.git)
   cd medisinc-appointments-api
