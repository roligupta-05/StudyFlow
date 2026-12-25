# StudyFlow – System Design Documentation

## 1. Introduction

StudyFlow is an academic task and deadline management system designed to help college students organize their academic activities, track assignments, and manage deadlines efficiently.

## 2. System Architecture

StudyFlow follows a client-server architecture.

The major components are:

- **Frontend:** HTML, Tailwind CSS and JavaScript provide the user interface.
- **Backend:** Java and Spring Boot handle application logic and API requests.
- **Database:** MySQL stores user accounts and academic task information.
- **Security:** Spring Security manages authentication and access control.

The frontend is served by the Spring Boot application.

## 3. Architecture Flow

1. The student opens the StudyFlow application in a web browser.
2. The frontend sends requests to the backend.
3. The backend processes requests through controllers and services.
4. Spring Data JPA communicates with the MySQL database.
5. The backend returns the response to the frontend.
6. The frontend updates the dashboard or task list.

## 4. Main System Modules

### 4.1 Authentication Module
- User registration
- User login
- Password hashing
- Session-based authentication

### 4.2 Task Management Module
- Create academic tasks
- View existing tasks
- Update task information
- Delete tasks
- Change task status

### 4.3 Priority and Deadline Module
- Assign task priorities
- Set due dates
- Track pending and completed tasks

### 4.4 Dashboard Module
- Display academic tasks
- Show task summaries
- Filter tasks by subject, priority and status

## 5. Database Design

The system uses MySQL with two main entities:

### User Entity
Stores registered user information.

### Task Entity
Stores academic task information, including:
- Task ID
- Title
- Subject
- Description
- Due date
- Priority
- Status
- Associated user

Each task is associated with its authenticated user.

## 6. Security Design

- Passwords are hashed using BCrypt.
- Spring Security manages authentication.
- Session-based authentication is used.
- User-specific task access is enforced.
- Database credentials are configured through environment variables.

## 7. Technology Stack

| Layer | Technology |
|---|---|
| Frontend | HTML, Tailwind CSS, JavaScript |
| Backend | Java 25, Spring Boot |
| Database | MySQL 8 |
| ORM | Spring Data JPA, Hibernate |
| Security | Spring Security, BCrypt |
| Build Tool | Maven |

## 8. Future Design Improvements

- Calendar-based task visualization
- Email deadline reminders
- Academic progress analytics
- Improved mobile responsiveness

---

**Project:** StudyFlow  
**Category:** Academic Task and Deadline Management System  
**Domain:** Web Application Development