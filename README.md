# First Java CRUD – REST API Extension

**Student ID:** `73959` | **Partner ID:** `72997` | **Stack:** Java 21, Spring Boot 3, Maven

## Description
Spring Boot REST API for managing customers (in-memory storage) with CRUD operations, name filtering, HTTP status codes (`200`, `201`, `204`, `400`, `404`), and a statistics endpoint added via cross-repository Pull Request.

## How to Run
    git clone https://github.com/vistula-team-project-73959/Java-Crud-Rest.git
    cd Java-Crud-Rest
    ./mvnw spring-boot:run

Server runs at `http://localhost:8080`.

## Endpoints
* `GET /api/customers` — get all customers (`?name=John` for filtering)
* `GET /api/customers/{id}` — get customer by ID
* `POST /api/customers` — create customer (`{"firstName":"Alex","lastName":"Brown","email":"alex@example.com"}`)
* `PUT /api/customers/{id}` — update customer
* `DELETE /api/customers/{id}` — delete customer
* `GET /api/customers/statistics` — get total customer count and contributor ID

## Screenshots (`doc/`)
* **CRUD Operations:** ![Screenshot 1](doc/1%20(1).png)
* **Error Handling (400 / 404):** ![Screenshot 2](doc/1%20(2).png)
* **Statistics Endpoint (`200 OK`):** ![Statistics](doc/img.png)

## Pull Requests
* **Incoming PR (from `72997`):** https://github.com/vistula-team-project-73959/Java-Crud-Rest/pull/1
* **Outgoing PR (to `72997`):** https://github.com/vistula-72997/First-Java-CRUD-REST/pull/1