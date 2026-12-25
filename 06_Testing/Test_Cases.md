# StudyFlow – Software Testing Documentation

## 1. Introduction

This document describes the test cases designed to verify the functionality of the StudyFlow Academic Task and Deadline Management System.

## 2. Testing Objectives

- Verify user registration and login.
- Check academic task creation and management.
- Verify task status updates.
- Check database persistence.
- Ensure users can access only their own tasks.
- Identify errors and unexpected application behaviour.

## 3. Test Environment

| Component | Technology |
|---|---|
| Operating System | Windows 11 |
| Frontend | HTML, Tailwind CSS, JavaScript |
| Backend | Java 25, Spring Boot |
| Database | MySQL 8 |
| Browser | Google Chrome |
| Build Tool | Maven |

## 4. Functional Test Cases

| Test ID | Test Scenario | Expected Result |
|---|---|---|
| TC-01 | Register with valid details | Account should be created |
| TC-02 | Register with an existing email | Duplicate registration should be rejected |
| TC-03 | Login with valid credentials | User should access the dashboard |
| TC-04 | Login with incorrect password | Login should be rejected |
| TC-05 | Add a task with valid details | Task should be created |
| TC-06 | Add a task with missing required fields | Validation should prevent invalid submission |
| TC-07 | View existing tasks | Saved tasks should be displayed |
| TC-08 | Update task details | Updated information should be saved |
| TC-09 | Change task status | New status should be displayed |
| TC-10 | Delete a task | Task should be removed |
| TC-11 | Refresh the application | Saved tasks should remain available |
| TC-12 | Filter tasks | Matching tasks should be displayed |
| TC-13 | Access another user's task | Unauthorized access should be denied |

## 5. Testing Types

### Functional Testing
Verifies that application features work according to requirements.

### Integration Testing
Checks communication between frontend, backend and database.

### Validation Testing
Checks whether invalid or incomplete user input is handled correctly.

### Database Testing
Verifies data storage, retrieval and persistence.

### Security Testing
Checks authentication and user-specific data access.

## 6. Test Result Summary

Test execution should be performed using valid and invalid inputs. Actual results and Pass/Fail status should be recorded after executing each test case.

## 7. Conclusion

The test cases provide a structured approach to evaluating StudyFlow. Testing helps identify defects and improve the reliability, security and usability of the application.

---

**Project:** StudyFlow  
**Testing Category:** Functional and Integration Testing