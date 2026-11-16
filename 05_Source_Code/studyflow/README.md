# StudyFlow

Spring Boot application for academic task and deadline management. The existing frontend is served by Spring Boot from `src/main/resources/static/index.html`.

## Requirements

- Java 17 or newer
- Maven 3.9+
- MySQL 8+

## Configure and run

Create a MySQL database or allow the configured MySQL URL to create it. Set credentials through environment variables rather than committing them:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your-local-password"
```

Then start the app from this directory:

```powershell
mvn spring-boot:run
```

Open `http://localhost:8080`. The demo login is `rohan.cs24@studyflow.edu` with password `demo123`; demo data is created the first time that login is used.

The REST API uses same-origin HTTP sessions, CSRF protection, and BCrypt password hashes. Task operations are scoped to the signed-in user.
