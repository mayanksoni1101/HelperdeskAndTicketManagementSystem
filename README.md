# Helpdesk and Ticket Management System

A backend REST API application built using **Java, Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL** to manage helpdesk operations, user accounts, support tickets, ticket assignments, and comments.

The goal of this project is to simplify support ticket management by providing structured APIs for creating, tracking, assigning, and managing support requests.

## 🚀 Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming Language |
| Spring Boot 4.x | Backend Framework |
| Spring Web MVC | REST API Development |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| PostgreSQL | Relational Database |
| Maven | Dependency Management |
| Jakarta Validation | Request Validation |
| Lombok | Boilerplate Code Reduction |
| Springdoc OpenAPI | API Documentation |
| Eclipse IDE | Development Environment |

## ✨ Features

### 1. User Management
- Register and manage users.
- Update user information.
- Retrieve users by ID and retrieve all users.
- Check for duplicate email addresses.
- Associate users with teams.

### 2. Team Management
- Create and manage teams.
- Retrieve team information.
- Update and delete teams.

### 3. Category Management
- Create and manage ticket categories.
- Retrieve category information.
- Update and delete categories.

### 4. Ticket Management
- Create support tickets.
- Retrieve tickets by ID and retrieve all tickets.
- Update ticket information.
- Manage ticket status and priority.
- Assign tickets to support agents.

### 5. Comment Management
- Add comments to tickets.
- Retrieve and manage ticket comments.

### 6. Exception Handling and Validation
- Centralized exception handling using `@RestControllerAdvice`.
- Custom exception handling.
- Request validation using Jakarta Validation.
- Handles invalid request bodies and controller method parameters.
- Consistent API response structure.

### 7. Pagination
- Pagination support for retrieving records.
- Configurable page number and page size.

## 🏗️ Project Architecture

The application follows a layered architecture to maintain separation of concerns.

```text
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

**Controller Layer:** Handles incoming HTTP requests and returns API responses.

**Service Layer:** Contains business logic and application operations.

**Repository Layer:** Handles database interactions using Spring Data JPA.

**Entity Layer:** Represents database tables and entity relationships.

**DTO Layer:** Handles request and response data transfer.

**Exception Layer:** Centralizes application exception handling.

## 📂 Project Structure

```text
src
 ├── main
 │    ├── java
 │    │    └── in
 │    │         └── helperdesk
 │    │              ├── controller
 │    │              ├── service
 │    │              ├── repository
 │    │              ├── entity
 │    │              ├── dto
 │    │              ├── exception
 │    │              └── HelperdeskAndTicketManagementSystemApplication.java
 │    │
 │    └── resources
 │         └── application.properties
 │
 └── test
      └── java
```

*Package and folder names may vary according to the current source code.*

## ⚙️ Getting Started

Follow these steps to run the project locally.

### Prerequisites

Make sure you have installed:

- Java JDK 25
- Maven
- PostgreSQL
- Eclipse IDE or another Java IDE
- Postman (for API testing)

### 1. Clone the Repository

```bash
git clone https://github.com/mayanksoni1101/HelperdeskAndTicketManagementSystem.git
```

### 2. Navigate to the Project

```bash
cd HelperdeskAndTicketManagementSystem
```

### 3. Create the PostgreSQL Database

Open PostgreSQL and execute:

```sql
CREATE DATABASE helperdesk_db;
```

### 4. Configure Database Connection

Update `src/main/resources/application.properties`.

```properties
spring.application.name=HelperdeskAndTicketManagementSystem

spring.datasource.url=jdbc:postgresql://localhost:5432/helperdesk_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Configure `DB_USERNAME` and `DB_PASSWORD` as environment variables in your IDE or operating system.

### 5. Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run the main application class directly from Eclipse.

## 📡 API Testing

You can test the REST APIs using **Postman**.

The application supports HTTP operations such as:

| HTTP Method | Operation |
|---|---|
| GET | Retrieve records |
| POST | Create records |
| PUT | Update records |
| PATCH | Partially update records |
| DELETE | Delete records |

Refer to the controller mappings for the exact API endpoints and request formats.

## 📖 API Documentation

The project includes Springdoc OpenAPI for API documentation.

Once the application is running, try:

```text
http://localhost:8080/swagger-ui/index.html
```

## 🧪 API Testing with Bruno

This project uses **[Bruno](https://www.usebruno.com/)** for developing, organizing, and testing REST APIs.

The Bruno API collection is included in this repository, allowing developers to import and execute API requests directly.

### 📁 API Collection Structure

The collection contains 27 API requests organized around the following modules:

| Module | Available Operations |
|---|---|
| User Management | Create, Read, Update, Delete |
| Team Management | Create, Read, Update, Delete |
| Category Management | Create, Read, Update, Delete |
| Ticket Management | Create, Read, Update, Delete, Assign, Update Status, Update Priority |
| Comment Management | Create, Read, Read by Ticket ID, Delete |

### 🚀 How to Import the Collection

1. Install [Bruno](https://www.usebruno.com/downloads).
2. Clone this GitHub repository.
3. Open Bruno.
4. Select **Open Collection**.
5. Browse to the `bruno` collection directory.
6. Open the `HelperDeskManagement API Collection`.
7. Start the Spring Boot application.
8. Execute the API requests.

### ⚙️ API Configuration

The current collection uses the following local API base URL:

```text
http://localhost:8080
```

Make sure the Spring Boot application is running before executing requests.

### 📝 Testing Notes

- Some requests depend on existing database records.
- Create the required users, teams, and categories before creating tickets.
- Use valid database IDs when testing update, delete, assignment, and comment operations.
- Pagination is supported by the collection's list requests.



## 🎯 Learning Objectives

Through this project, I am working on:

- Building RESTful APIs using Spring Boot.
- Implementing layered application architecture.
- Understanding entity relationships using JPA and Hibernate.
- Working with PostgreSQL databases.
- Implementing DTOs and request validation.
- Creating custom exceptions and global exception handling.
- Implementing pagination.
- Managing ticket assignment and business logic.
- Testing APIs using Postman.

## 🔮 Future Enhancements

- Spring Security integration.
- JWT-based authentication and authorization.
- Role-based access control.
- Ticket filtering and searching.
- Email notifications.
- Docker-based deployment.
- Unit and integration testing.
- Cloud deployment.

## 👨‍💻 Developer

**Mayank Soni**

Aspiring Java Backend Developer

**GitHub:** [mayanksoni1101](https://github.com/mayanksoni1101)

---

⭐ If you find this project interesting, feel free to explore the repository and share your feedback!
