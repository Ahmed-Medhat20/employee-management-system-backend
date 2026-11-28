# Employee Management System

A RESTful Employee Management API built with Java and Spring Boot. The application provides CRUD operations for managing employee records, with input validation, centralized exception handling, and MySQL database integration.

## Technologies

- **Java 25**
- **Spring Boot 4.1.1**
- Spring Web MVC
- Spring Data JPA
- Hibernate
- MySQL
- Jakarta Bean Validation
- Swagger / OpenAPI
- Maven

## Features

- Create a new employee
- Retrieve all employees
- Retrieve an employee by ID
- Update employee information
- Delete an employee
- Validate incoming request data
- Prevent duplicate employee email addresses
- Handle exceptions centrally with meaningful HTTP responses
- Document API endpoints using Swagger UI
- Use DTOs to separate API requests and responses from database entities

## Employee Information

Each employee record contains:

| Field | Description |
|---|---|
| id | Unique employee identifier |
| firstName | Employee's first name |
| lastName | Employee's last name |
| email | Unique email address |
| salary | Employee's salary |
| phone | Phone number |
| department | Employee's department |
| joiningDate | Employee's joining date |

## Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.ahmedmedhat.employee_management_system
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── exception
│   │       ├── repository
│   │       ├── service
│   │       └── EmployeeManagementSystemApplication.java
│   └── resources
│       └── application.properties
└── test
    └── java
```

## Getting Started

### Prerequisites

- Java 25 or compatible JDK
- MySQL
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Ahmed-Medhat20/employee-management-system-backend.git
cd employee-management-system
```

### 2. Create the database

Create a MySQL database:

```sql
CREATE DATABASE employee_management;
```

### 3. Configure environment variables

The application requires the following environment variables:

```text
DB_URL=jdbc:mysql://localhost:3306/employee_management
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

Configure these variables in your IDE or operating system before starting the application.

See `.env.example` for the required configuration.

**Note:** Spring Boot does not automatically load `.env` files.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## API Endpoints

Base URL: `/api/employees`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Retrieve all employees |
| GET | `/api/employees/{id}` | Retrieve an employee by ID |
| POST | `/api/employees` | Create an employee |
| PUT | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Delete an employee |

## Example Request

### Create an employee

**POST** `/api/employees`

```json
{
  "firstName": "Ahmed",
  "lastName": "Mohamed",
  "email": "ahmed@example.com",
  "salary": 15000.00,
  "phone": "01012345678",
  "department": "IT",
  "joiningDate": "2026-01-15"
}
```

### Example Response

```json
{
  "id": 1,
  "firstName": "Ahmed",
  "lastName": "Mohamed",
  "email": "ahmed@example.com",
  "salary": 15000.00,
  "phone": "01012345678",
  "department": "IT",
  "joiningDate": "2026-01-15"
}
```

## Validation and Exception Handling

The application includes:

- Required-field validation
- Email format validation
- Salary validation
- Joining-date validation
- Duplicate email detection
- Employee-not-found handling
- Centralized exception handling using `@RestControllerAdvice`

### HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 OK | Request completed successfully |
| 201 Created | Employee created successfully |
| 204 No Content | Employee deleted successfully |
| 400 Bad Request | Invalid request data |
| 404 Not Found | Employee does not exist |
| 409 Conflict | Duplicate email address |

## API Documentation

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI documentation:

```text
http://localhost:8080/api-docs
```

## License

This project was developed for learning and portfolio purposes.