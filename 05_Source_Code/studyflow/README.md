# StudyFlow – Backend Application

This directory contains the Spring Boot backend for StudyFlow, an academic task and deadline management system.

## Technology Stack

- Java 25
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL 8
- Maven

## Backend Features

- User registration and authentication
- Secure password hashing using BCrypt
- Session-based authentication
- CSRF protection
- REST API for task management
- User-specific task operations
- Persistent storage using MySQL

## Requirements

Before running the application, install:

- Java 25
- Maven 3.9 or later
- MySQL 8 or later

## Database Configuration

Configure your database credentials through environment variables.

**Windows PowerShell:**

```powershell
$env:DB_USERNAME = "root"
$secure = Read-Host "Enter MySQL password" -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password
Remove-Variable secure
```

The application uses the following default database URL:

```text
jdbc:mysql://localhost:3306/studyflow
```

The configured JDBC URL can create the database automatically if it does not already exist. Ensure your MySQL server is running.

Never commit database passwords or other secrets to GitHub.

## Run the Application

Open PowerShell in this directory and execute:

```powershell
mvn spring-boot:run
```

Once the application starts successfully, open:

http://localhost:8080

## Frontend Integration

The frontend is served directly by Spring Boot from:

```text
src/main/resources/static/index.html
```

This allows the frontend and backend REST API to operate from the same origin.

## Project Structure

```text
studyflow/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/academic/studyflow/
│       │       ├── config/
│       │       ├── controller/
│       │       ├── dto/
│       │       ├── entity/
│       │       ├── exception/
│       │       ├── repository/
│       │       └── service/
│       └── resources/
│           ├── application.properties
│           └── static/
│               └── index.html
├── pom.xml
└── README.md
```

*Note: The package folders above describe the logical backend components; refer to the actual source tree for their precise locations.*