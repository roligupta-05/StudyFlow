# STUDYFLOW
## Academic Task and Deadline Management System

**Project Report**

**Submitted by:** Roli Gupta  
**Course:** Bachelor of Technology  
**Branch:** Computer Science and Engineering  
**Project Type:** Web Application Development

---

## 1. Abstract

StudyFlow is a web-based academic task and deadline management system developed to help college students organize their academic responsibilities. The application allows students to manage assignments, track deadlines, set priorities and monitor task completion through a centralized dashboard.

The system uses Java and Spring Boot for backend development, HTML, Tailwind CSS and JavaScript for the frontend, and MySQL for database management.

## 2. Introduction

College students frequently manage multiple assignments, practical work, examinations and project deadlines. Managing these responsibilities manually can lead to missed deadlines and poor organization.

StudyFlow aims to provide a simple and centralized platform for managing academic tasks efficiently.

## 3. Problem Statement

Students often face difficulties in:
- Tracking multiple academic deadlines.
- Organizing tasks subject-wise.
- Identifying high-priority assignments.
- Monitoring pending and completed work.
- Maintaining academic task records.

StudyFlow addresses these problems through a dedicated task management application.

## 4. Objectives

- Develop a user-friendly academic task management system.
- Provide secure user authentication.
- Enable task creation, editing and deletion.
- Manage deadlines and task priorities.
- Track task completion status.
- Store information in a relational database.

## 5. Technology Used

| Component | Technology |
|---|---|
| Frontend | HTML, Tailwind CSS, JavaScript |
| Backend | Java 25, Spring Boot |
| Database | MySQL 8 |
| ORM | Spring Data JPA, Hibernate |
| Security | Spring Security, BCrypt |
| Build Tool | Maven |
| IDE | Visual Studio Code |

## 6. Main Features

1. User registration and login.
2. Academic task creation and management.
3. Subject-wise task organization.
4. Priority and deadline management.
5. Pending and completed status tracking.
6. Dashboard and task filtering.
7. Persistent data storage using MySQL.

## 7. System Architecture

StudyFlow follows a client-server architecture. The frontend communicates with the Spring Boot backend, which processes requests and interacts with the MySQL database through Spring Data JPA.

## 8. Database Design

The application primarily uses two entities:

- **User:** Stores registered user information.
- **Task:** Stores task details and associates each task with its respective user.

## 9. Testing

Functional and integration test cases are documented in the `06_Testing` folder. Testing covers authentication, task operations, validation, persistence and access control.

Actual execution results should be recorded separately.

## 10. Limitations

- The initial version focuses on individual students.
- AI-based task recommendations are not included.
- Collaborative task management is outside the current scope.
- Automated email notifications are not currently included.

## 11. Future Enhancements

- Calendar-based task scheduling.
- Email deadline reminders.
- Academic progress analytics.
- Improved mobile responsiveness.
- Collaborative academic task management.

## 12. Conclusion

StudyFlow provides a centralized solution for organizing academic responsibilities and tracking deadlines. The project demonstrates the practical application of frontend development, Java programming, Spring Boot, database management and software engineering concepts.

---

**Project Name:** StudyFlow  
**Developed by:** Roli Gupta  
**Department:** Computer Science and Engineering