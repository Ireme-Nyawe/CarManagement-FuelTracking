# Car Management & Fuel Tracking

**AEM Academy-10 – CodeHills Technical Assessment**

This project demonstrates Java Backend Skills with clean architecture, Spring Boot fundamentals, Servlet integration, custom exception handling, and real-world CLI-to-API interaction and lifecycle.

---

## Project Overview

The system allows a user to:

* Register cars
* Add fuel entries to a car
* View fuel statistics (total fuel, total cost, average consumption)

The project is build with **two independent modules**:

```
car-management-fuel-tracking/
│
├── backend/   → Spring Boot REST API + manual Servlet
├── cli/       → Java CLI client (separate executable)
└── README.md
```

---

## Backend Module

### Purpose

The backend exposes REST APIs for car and fuel management and includes **one manual Java Servlet** to demonstrate understanding of the servlet lifecycle beyond Spring abstractions.

### Key Characteristics

* Java 17
* Spring Boot
* In-memory storage (Lists and Maps)
* No database
* No authentication
* Shared service layer (REST + Servlet)

---

### Backend Package Structure

```
backend/src/main/java/com/codehills/carmanagement
│
├── controller/   → REST endpoints
├── servlet/      → Manual HttpServlet
├── service/      → Business logic
├── repository/   → In-memory storage
├── model/        → Domain models
├── dto/          → API request/response objects
├── exception/    → Custom exceptions
└── config/       → Servlet registration
```

### Structure Rationale

* **controller**: Handles HTTP concerns only (request mapping, status codes)
* **service**: Central business logic, reused by REST and Servlet
* **repository**: Isolated in-memory storage
* **model**: Core domain objects (`Car`, `FuelEntry`, `FuelStats`)
* **dto**: Clear API boundaries
* **exception**: Clean error handling with meaningful HTTP responses
* **config**: Explicit servlet registration

---

## Backend Endpoints

### REST API

| Method | Endpoint                    | Description         |
| ------ | --------------------------- | ------------------- |
| POST   | `/api/cars`                 | Create a new car    |
| GET    | `/api/cars`                 | List all cars       |
| POST   | `/api/cars/{id}/fuel`       | Add fuel entry      |
| GET    | `/api/cars/{id}/fuel/stats` | Get fuel statistics |

### Manual Servlet (Mandatory)

| Method | Endpoint                         |
| ------ | -------------------------------- |
| GET    | `/servlet/fuel-stats?carId={id}` |

Servlet requirements met:

* Extends `HttpServlet`
* Overrides `doGet`
* Manual query parameter parsing
* Explicit content type and status codes
* Reuses the service layer

---

## CLI Module

### Purpose

The CLI is a **standalone Java application** that communicates with the backend via HTTP.
It demonstrates client-side interaction using **standard Java libraries**.

### Technologies

* Java 17
* `java.net.http.HttpClient`
* Jackson (JSON serialization)

### CLI Structure

```
cli/src/main/java/com/codehills/cli
│
├── CarCliApplication.java   → Main entry point
└── dto/                     → CLI DTOs
```

---

## CLI Commands

### Create Car

```
create-car --brand Toyota --model Corolla --year 2018
```

### Add Fuel

```
add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000
```

### Fuel Statistics

```
fuel-stats --carId 1
```

**Example Output**

```
Total fuel: 120 L
Total cost: 155.00
Average consumption: 6.4 L/100km
```

---

## How to Run the Project

### Prerequisites

* Java 17+
* Maven
* Git

---

### 1. Clone the Repository

```
git clone <https://github.com/Ireme-Nyawe/CarManagement-FuelTracking.git-url>
cd CarManagement-FuelTracking
```

---

### 2. Run Backend Server

```
cd backend
run-server
```

Backend starts on:

```
http://localhost:8080
```

---

### 3. Run CLI Commands

```
cd cli
mvn clean package
```

Run using helper script:

```
run-command comand-with parameter/s
run-command create-car --brand Toyota --model Corolla --year 2018
```

---

## Design approches

* In-memory storage to match assessment scope
* Manual servlet to demonstrate low-level HTTP understanding
* DTOs to keep API boundaries clean
* Custom exceptions for meaningful error responses
* No overengineering only clean comply with requirements

---
Developed by

**Jean Pierre AKIMANA(InOnO)**
