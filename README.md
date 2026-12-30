# Helpdesk and Ticket Management System

A backend REST API project built with **Java 25, Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL**. The application is designed to manage users, teams, ticket categories, support tickets, and ticket comments.

The repository also includes an API collection that can be opened and used with **Bruno** to test the application's REST endpoints.

## Table of Contents

- [Project Overview](#project-overview)
- [Technology Stack](#technology-stack)
- [Features](#features)
- [Project Architecture](#project-architecture)
- [API Endpoints](#api-endpoints)
- [API Testing with Bruno](#api-testing-with-bruno)
- [Getting Started](#getting-started)
- [Database Configuration](#database-configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Future Enhancements](#future-enhancements)
- [Author](#author)

## Project Overview

The Helpdesk and Ticket Management System provides REST APIs for handling support requests. Users can be managed, tickets can be created and categorized, and tickets can be assigned to support agents. The application also supports comments on tickets and updates to ticket status and priority.

This project is being developed to practise backend application development, REST API design, layered architecture, database relationships, validation, and exception handling using the Spring ecosystem.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.x | Backend application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Data access and repository layer |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| Jakarta Validation | Request validation |
| Lombok | Boilerplate code reduction |
| Springdoc OpenAPI | API documentation |
| Bruno | API development and testing |
| Eclipse IDE | Development environment |

## Features

### User Management
- Create users.
- Retrieve all users with pagination.
- Retrieve a user by ID.
- Update user information.
- Delete users.
- Associate users with teams.
- Check for duplicate email addresses.

### Team Management
- Create teams.
- Retrieve all teams with pagination.
- Retrieve a team by ID.
- Update teams.
- Delete teams.

### Category Management
- Create ticket categories.
- Retrieve all categories with pagination.
- Retrieve a category by ID.
- Update categories.
- Delete categories.

### Ticket Management
- Create support tickets.
- Retrieve all tickets with pagination.
- Retrieve a ticket by ID.
- Update ticket details.
- Delete tickets.
- Assign tickets to support agents.
- Update ticket status.
- Update ticket priority.

### Comment Management
- Add comments to tickets.
- Retrieve all comments with pagination.
- Retrieve comments for a particular ticket.
- Delete comments.

### Validation and Exception Handling
- Validate incoming request data using Jakarta Validation.
- Handle application exceptions centrally using `@RestControllerAdvice`.
- Return structured API responses for handled exceptions.
- Handle invalid request-body and controller-parameter validation.

## Project Architecture

The application follows a layered architecture:

```text
Client (Bruno / Postman)
          |
          v
    Controller Layer
          |
          v
      Service Layer
          |
          v
    Repository Layer
          |
          v
   PostgreSQL Database
```

- **Controller layer:** Receives HTTP requests and exposes REST endpoints.
- **Service layer:** Contains application and business logic.
- **Repository layer:** Performs database operations using Spring Data JPA.
- **Entity layer:** Represents persistent application data and relationships.
- **DTO layer:** Defines request and response data structures.
- **Exception layer:** Handles application exceptions centrally.

## API Endpoints

The following endpoints are represented in the included Bruno collection. The base URL used by the collection is `http://localhost:8080`.

### Users

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users` | Create a user |
| GET | `/api/users?page=0&size=10` | Get users (paginated) |
| GET | `/api/users/{id}` | Get a user by ID |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |

### Teams

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/teams` | Create a team |
| GET | `/api/teams?page=0&size=10` | Get teams (paginated) |
| GET | `/api/teams/{id}` | Get a team by ID |
| PUT | `/api/teams/{id}` | Update a team |
| DELETE | `/api/teams/{id}` | Delete a team |

### Categories

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/categories` | Create a category |
| GET | `/api/categories?page=0&size=10` | Get categories (paginated) |
| GET | `/api/categories/{id}` | Get a category by ID |
| PUT | `/api/categories/{id}` | Update a category |
| DELETE | `/api/categories/{id}` | Delete a category |

### Tickets

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tickets` | Create a ticket |
| GET | `/api/tickets?page=0&size=10` | Get tickets (paginated) |
| GET | `/api/tickets/{id}` | Get a ticket by ID |
| PUT | `/api/tickets/{id}` | Update a ticket |
| DELETE | `/api/tickets/{id}` | Delete a ticket |
| PATCH | `/api/tickets/{id}/assign` | Assign a ticket to an agent |
| PATCH | `/api/tickets/{id}/status` | Update ticket status |
| PATCH | `/api/tickets/{id}/priority` | Update ticket priority |

### Comments

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tickets/{ticketId}/comments` | Add a comment to a ticket |
| GET | `/api/comments?page=0&size=10` | Get comments (paginated) |
| GET | `/api/tickets/{ticketId}/comments` | Get comments for a ticket |
| DELETE | `/api/comments/{id}` | Delete a comment |

> **Note:** These are the routes present in the supplied Bruno collection. Check the application's controller mappings if you change endpoint paths.

## API Testing with Bruno

This repository includes the **HelperDeskManagement API Collection** in OpenCollection YAML format for use with Bruno.

### Collection contents

The collection contains 27 requests across five modules:

- User Management — 5 requests
- Team Management — 5 requests
- Category Management — 5 requests
- Ticket Management — 8 requests
- Comment Management — 4 requests

### How to open the collection

1. Install [Bruno](https://www.usebruno.com/downloads).
2. Clone this repository.
3. Open Bruno.
4. Choose **Open Collection**.
5. Select the collection directory containing `opencollection.yml` (for example, `bruno/` if you place the collection there).
6. Start the Spring Boot application.
7. Run the requests from Bruno.

The collection currently uses this local base URL:

```text
http://localhost:8080
```

### Suggested request order

Some requests depend on records created by earlier requests. For a fresh database, use this order:

1. Create a team.
2. Create users and assign them to an existing team.
3. Create ticket categories.
4. Create tickets using valid category and user IDs.
5. Assign tickets to support agents.
6. Update ticket status or priority.
7. Add and retrieve ticket comments.

The sample requests contain example record IDs. If your database has different IDs, update the IDs in the relevant Bruno requests before running them.

## Getting Started

### Prerequisites

Make sure the following are installed:

- JDK 25
- Maven
- PostgreSQL
- Bruno (for API testing)
- Eclipse IDE or another Java IDE

### 1. Clone the repository

```bash
git clone https://github.com/mayanksoni1101/HelperdeskAndTicketManagementSystem.git
```

### 2. Open the project

Open the cloned project in Eclipse as an existing Maven project, or open it in your preferred Java IDE.

### 3. Create the database

Create a PostgreSQL database:

```sql
CREATE DATABASE helperdesk_db;
```

### 4. Configure database credentials

Configure the following properties in `src/main/resources/application.properties`:

```properties
spring.application.name=HelperdeskAndTicketManagementSystem

spring.datasource.url=jdbc:postgresql://localhost:5432/helperdesk_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Set `DB_USERNAME` and `DB_PASSWORD` in your operating system or IDE run configuration. Do not commit real database passwords to GitHub.

## Running the Application

Run the application using Maven:

```bash
mvn spring-boot:run
```

Alternatively, run the main Spring Boot application class from your IDE.

Make sure PostgreSQL is running and the configured database is available before starting the application.

## API Documentation

If Springdoc OpenAPI is enabled and the application is running, open:

```text
http://localhost:8080/swagger-ui/index.html
```
## Frontend Integration

This backend pairs with the companion **React + Vite** frontend repository: **[Helperdesk_Frontend](https://github.com/mayanksoni1101/Helperdesk_Frontend)**.

### Key Frontend Capabilities
- **Tickets Dashboard:** KPI summary cards, pagination, and live filtering by status and priority via `GET /api/tickets/filter`.
- **Create Ticket:** Form dynamically populated with live Categories and Users from the backend.
- **Ticket Detail View:** Status updates, agent assignment, and comment CRUD.
- **Admin Panel:** Tabbed CRUD interface for managing Users, Teams, and Categories with error banners for foreign key constraints.

### CORS Configuration
To allow requests from the local Vite dev server (`http://localhost:5173`), ensure `CorsConfig.java` allows that origin along with `GET`, `POST`, `PUT`, `PATCH`, `DELETE`, and `OPTIONS` on `/api/**`.

### Running Both Together Locally
1. Start the **Spring Boot backend** (`http://localhost:8080`):
   ```bash
   .\mvnw.cmd spring-boot:run
   ```
2. In a separate terminal, clone and start the **React frontend** (`http://localhost:5173`):
   ```bash
   git clone [https://github.com/mayanksoni1101/Helperdesk_Frontend.git](https://github.com/mayanksoni1101/Helperdesk_Frontend.git)
   cd Helperdesk_Frontend
   npm install
   npm run dev
   ```
3. Open `http://localhost:5173` in your browser.

## Future Enhancements

Potential improvements planned for the project:

- Spring Security integration.
- JWT-based authentication and authorization.
- Role-based access control.
- Ticket search and filtering.
- Email notifications.
- Docker-based application setup.
- Unit and integration test coverage.
- Cloud deployment.

## Author

**Mayank Soni**

GitHub: [mayanksoni1101](https://github.com/mayanksoni1101)

---

If you find this project useful or have suggestions, feel free to explore the repository and share your feedback.
