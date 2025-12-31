# Car Management & Fuel Tracking

This repository contains two modules:

- backend/: Spring Boot REST API with in-memory storage and Servlet integration
- cli/: Java CLI client communicating with the backend via HTTP

---

## Backend Module Structure

The backend module is organized with clear separation of concerns:

- `controller`: REST API endpoints  
- `servlet`: manual HttpServlet integration  
- `service`: business logic and calculations  
- `repository`: in-memory storage (optional but clean)  
- `model`: domain entities (`Car`, `FuelEntry`, `FuelStats`)  
- `dto`: API request/response objects (`CreateCarRequest`, `AddFuelRequest`, `FuelStatsResponse`)  
- `exception`: custom error handling (`NotFoundException`, `BadRequestException`)
