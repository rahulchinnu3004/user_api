# User API

A RESTful backend service built using **Spring Boot** that provides user management and authentication functionality. The project demonstrates backend development fundamentals including REST APIs, JWT-based authentication, protected endpoints, and structured application development.

## Features

- **User Management** – User API functionality.
- **Authentication** – Authentication using JWT.
- **Authorization** – Protect endpoints using authentication.
- **JWT Token** – Token-based authentication for accessing protected APIs.
- **RESTful Architecture** – Structured HTTP endpoints.
- **Maven** – Dependency management and project build.
- **Spring Boot** – Backend application framework.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Backend framework |
| Spring Security | Authentication and authorization |
| JWT | Token-based authentication |
| Maven | Dependency management |
| REST API | API communication |

## Project Structure

```text
user-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── .gitignore
```

## Getting Started

### Prerequisites

- Java
- Maven (or the included Maven Wrapper)

### Clone the repository

```bash
git clone git@github.com:rahulchinnu3004/user_api.git
cd user_api
```

### Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

The application will start on the configured server port.

## Authentication Flow

1. A user submits authentication credentials.
2. The backend validates the credentials.
3. Upon successful authentication, a JWT token is generated.
4. The client uses the token to access protected endpoints.
5. The backend validates the token before granting access.

## API Usage

Authenticated requests should include the JWT token in the Authorization header:

```http
Authorization: Bearer <your_token>
```

## Learning Objectives

This project was developed as a personal backend engineering project to explore and implement:

- Spring Boot application development.
- REST API design.
- Authentication and authorization.
- JWT-based security.
- Securing protected API endpoints.
- Maven-based project management.

## Future Improvements

- Role-based authorization.
- Refresh token implementation.
- Database integration improvements.
- Unit and integration testing.
- Docker containerization.
- API documentation using Swagger / OpenAPI.

## Author

**Rahul**

GitHub: [rahulchinnu3004](https://github.com/rahulchinnu3004)
