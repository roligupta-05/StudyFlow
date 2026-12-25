# StudyFlow – Academic Task and Deadline Management System

StudyFlow is a web-based academic task management application designed to help college students organize assignments, track deadlines, manage priorities, and monitor their academic progress through a centralized dashboard.

## Overview

Students often manage assignments, practical submissions, examinations, and project deadlines across different platforms. StudyFlow provides a single platform to organize these academic responsibilities efficiently.

## Features

- **User Authentication:** User registration and login.
- **Task Management:** Create, view, update, and delete academic tasks.
- **Deadline Management:** Set and manage task due dates.
- **Priority Management:** Organize tasks by priority.
- **Status Tracking:** Track pending and completed tasks.
- **Dashboard:** View summarized academic tasks.
- **Task Filtering:** Filter tasks by subject, status, and priority.
- **Data Persistence:** Store user and task information in MySQL.
- **User-Specific Data:** Keep task operations associated with the authenticated user.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | HTML, Tailwind CSS, JavaScript |
| Backend | Java 25, Spring Boot |
| Database | MySQL 8 |
| Build Tool | Maven |
| Security | Spring Security, BCrypt |
| Version Control | Git and GitHub |

## Project Structure

```text
StudyFlow/
├── 01_Project_Proposal/
├── 02_SRS/
├── 03_UML_Diagrams/
├── 04_Design/
├── 05_Source_Code/
│   └── studyflow/
│       ├── src/
│       ├── pom.xml
│       └── README.md
├── 06_Testing/
├── 07_Final_Report/
└── README.md
```

## Getting Started

### Prerequisites

- Java 25
- Maven 3.9+
- MySQL 8+

### Installation and Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/roligupta-05/StudyFlow.git
   ```

2. Navigate to the backend directory:

   ```bash
   cd StudyFlow/05_Source_Code/studyflow
   ```

3. Configure your MySQL database credentials using environment variables:

   **PowerShell:**

   ```powershell
   $env:DB_USERNAME = "root"
   $secure = Read-Host "Enter MySQL password" -AsSecureString
   $env:DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password
   Remove-Variable secure
   ```

4. Start the application:

   ```bash
   mvn spring-boot:run
   ```

5. Open your browser:

   http://localhost:8080

For detailed backend setup instructions, see [Backend README](./05_Source_Code/studyflow/README.md).

## Development Approach

StudyFlow follows Software Engineering practices, including:

- Requirement analysis
- Software design and system modelling
- Application development
- Testing and debugging
- Documentation and maintenance

## Project Scope

The initial version focuses on individual students and their academic task management needs.

Features such as AI-powered recommendations, collaborative task management, messaging notifications, and a native mobile application are outside the current scope.

## Future Enhancements

- Calendar-based task visualization
- Email reminders for upcoming deadlines
- Enhanced analytics and progress reports
- Responsive mobile-first improvements

## Screenshots

### Dashboard
![StudyFlow Dashboard](./screenshots/dashboard.png)

### Task Management
![StudyFlow Task Management](./screenshots/task-management.png)

### Login Page
![StudyFlow Login](./screenshots/login.png)

## Author

**Roli Gupta**

B.Tech – Computer Science and Engineering

GitHub: [@roligupta-05](https://github.com/roligupta-05)

---

*StudyFlow – Plan Better. Stay Organized. Learn Smarter.*