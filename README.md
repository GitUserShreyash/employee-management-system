# Employee Management System

A secure **Role-Based Employee Management System** built using **Spring Boot**, **Spring Security**, **JWT Authentication**, **Spring Data JPA**, and **MySQL**.

The system provides separate modules for **Admin**, **Manager**, and **Employee** with secure access control and REST APIs.

---

## Features

### Admin Module

* Admin Login
* Add Manager
* Delete Manager
* Delete Employee
* View All Managers
* View All Employees
* View Employee Count
* View Manager Count
* Assign Duties to Managers
* Assign Duties to Employees
* Update Employee Account Status
* View All Leave Applications

### Manager Module

* Manager Login
* View Employees
* Assign Duties to Employees
* View Duties Assigned By Manager
* View Own Duties
* Apply Leave
* View Leave History
* Approve/Reject Employee Leave Requests
* Change Password
* Forgot Password
* Reset Password via Email Token

### Employee Module

* Employee Registration
* Employee Login
* View Profile
* View Assigned Duties
* Apply Leave
* View Leave History

### Security Features

* JWT Authentication
* Role-Based Authorization
* Protected REST APIs
* Password Reset Token Mechanism
* DTO-Based Responses
* Global Exception Handling

---

## Technology Stack

### Backend

* Java 17
* Spring Boot
* Spring MVC
* Spring Data JPA
* Spring Security
* JWT (JSON Web Token)

### Database

* MySQL 8

### Build Tool

* Maven

### Utilities

* Lombok
* Jakarta Persistence API

---

## Project Architecture

```text
┌─────────────────┐
│   Controllers   │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│    Services     │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│  Repositories   │
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│     MySQL       │
└─────────────────┘
```

### Layer Description

#### Controller Layer

Handles incoming HTTP requests and sends responses.

#### Service Layer

Contains business logic.

#### Repository Layer

Performs database operations using Spring Data JPA.

#### DTO Layer

Transfers only required data to clients.

#### Security Layer

Handles JWT generation, validation, and authorization.

---

## Database Entities

### Admin

Stores administrator credentials and information.

### Manager

Stores manager details and authentication information.

### Employee

Stores employee details and account status.

### Duty

Stores tasks assigned to managers and employees.

### Leave

Stores leave applications and approval status.

### ResetToken

Stores password reset tokens and expiry information.

---

## Authentication Flow

### Login Request

```json
{
  "username": "john",
  "password": "password123"
}
```

### Login Response

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "role": "EMPLOYEE"
}
```

### Accessing Protected APIs

Include JWT token in request header:

```http
Authorization: Bearer <jwt_token>
```

---

## REST API Endpoints

### Admin APIs

```
| Method | Endpoint                                           |
| ------ | -------------------------------------------------- |
| POST   | `/ems/admin/login`                                 |
| POST   | `/ems/admin/managers`                              |
| GET    | `/ems/admin/managers`                              |
| GET    | `/ems/admin/employees`                             |
| DELETE | `/ems/admin/managers/{id}`                         |
| DELETE | `/ems/admin/employees/{id}`                        |
| POST   | `/ems/admin/managers/{managerId}/duties`           |
| POST   | `/ems/admin/employees/{employeeId}/duties`         |
| PUT    | `/ems/admin/employees/{employeeId}/account-status` |
| GET    | `/ems/admin/managers/count`                        |
| GET    | `/ems/admin/employees/count`                       |
| GET    | `/ems/admin/leaves`                                |
```

### Manager APIs

```
| Method | Endpoint                                         |
| ------ | ------------------------------------------------ |
| POST   | `/ems/manager/login`                             |
| GET    | `/ems/manager/employees`                         |
| POST   | `/ems/manager/employees/{employeeId}/duties`     |
| GET    | `/ems/manager/duties`                            |
| GET    | `/ems/manager/assigned-duties`                   |
| POST   | `/ems/manager/leaves`                            |
| GET    | `/ems/manager/leaves`                            |
| PUT    | `/ems/manager/employees/leaves/{leaveId}/status` |
| PUT    | `/ems/manager/change-password`                   |
| POST   | `/ems/manager/forgot-password`                   |
| POST   | `/ems/manager/reset-password`                    |
| GET    | `/ems/manager/validate-token/{token}`            |

```

### Employee APIs

```

| Method | Endpoint                 |
| ------ | ------------------------ |
| POST   | `/ems/employee/register` |
| POST   | `/ems/employee/login`    |
| GET    | `/ems/employee/profile`  |
| GET    | `/ems/employee/duties`   |
| POST   | `/ems/employee/leaves`   |
| GET    | `/ems/employee/leaves`   |

```
---

## Exception Handling

The project uses centralized exception handling through a Global Exception Handler.

### Custom Exceptions

* AdminNotFoundException
* ManagerNotFoundException
* EmployeeNotFoundException
* DutyNotFoundException
* LeaveNotFoundException
* EmailAlreadyExistsException
* EmployeeAlreadyExistsException

### Sample Error Response

```json
{
  "timestamp": "2026-06-08T10:00:00",
  "status": 404,
  "error": "Employee not found"
}
```

---

## Security Design

Sensitive information is never exposed directly to API consumers.

DTOs are used to hide:

* Passwords
* JWT Secrets
* Internal Relationships
* Database Implementation Details

JWT tokens provide stateless authentication and authorization.

---

## Skills Demonstrated

* Core Java
* Object-Oriented Programming (OOP)
* Collections Framework
* Exception Handling
* Spring Boot
* Spring MVC
* Spring Data JPA
* Spring Security
* JWT Authentication
* REST API Development
* MySQL
* DTO Mapping
* Layered Architecture
* Maven
* Git
* GitHub

---

## Future Enhancements

* React Frontend
* Swagger/OpenAPI Documentation
* Docker Deployment
* Unit Testing with JUnit
* Mockito Testing
* CI/CD Pipeline using GitHub Actions
* Attendance Management
* Payroll Module
* Email Notifications
* Reporting Dashboard

---

## Running the Project

### Clone Repository

```bash
git clone https://github.com/<your-username>/employee-management-system.git
```

### Move to Project Directory

```bash
cd employee-management-system
```

### Create Database

```sql
CREATE DATABASE ems;
```

### Configure Database

Update your database credentials inside:

```text
src/main/resources/application.properties
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080/ems
```

---

## Author

**Shreyash**

Java Backend Developer

---

## License

This project is developed for educational and portfolio purposes.
