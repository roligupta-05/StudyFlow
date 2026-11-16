package com.academic.studyflow.service;

import com.academic.studyflow.dto.LoginRequest;
import com.academic.studyflow.dto.RegisterRequest;
import com.academic.studyflow.model.Task;
import com.academic.studyflow.model.User;
import com.academic.studyflow.repository.TaskRepository;
import com.academic.studyflow.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class AuthService {

    public static final String SESSION_USER_ID = "studyflow.userId";
    private static final String DEMO_EMAIL = "rohan.cs24@studyflow.edu";
    private static final String DEMO_PASSWORD = "demo123";

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, TaskRepository taskRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.findByEmailIgnoreCase(email).isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }
        return userRepository.save(new User(
            request.name().trim(),
            email,
            passwordEncoder.encode(request.password())
        ));
    }

    @Transactional(readOnly = true)
    public User authenticate(LoginRequest request) {
        User user = userRepository.findByEmailIgnoreCase(request.email().trim())
            .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }
        return user;
    }

    @Transactional
    public User demoAccount() {
        User user = userRepository.findByEmailIgnoreCase(DEMO_EMAIL).orElseGet(() ->
            userRepository.save(new User(
                "Rohan Kulkarni",
                DEMO_EMAIL,
                passwordEncoder.encode(DEMO_PASSWORD)
            ))
        );

        if (!taskRepository.existsByUser_UserId(user.getUserId())) {
            LocalDate today = LocalDate.now();
            List<Task> sampleTasks = List.of(
                new Task("SRS Document & UML Use Case Diagrams", "Software Engineering",
                    "Prepare the StudyFlow requirements and diagrams for project review.",
                    today.plusDays(2), "High", "In Progress", user),
                new Task("DBMS Lab Practical 5: SQL Joins & Normalization",
                    "Database Management Systems", "Complete the SQL joins and normalization practical.",
                    today.minusDays(2), "High", "Pending", user),
                new Task("CPU Scheduling Algorithms Simulation in C", "Operating Systems",
                    "Implement FCFS, SJF, and Round Robin scheduling algorithms.",
                    today.plusDays(5), "Medium", "Pending", user),
                new Task("Binary Search Tree & AVL Rotations Assignment",
                    "Data Structures & Algorithms", "Complete the tutorial problems on self-balancing trees.",
                    today.minusDays(4), "Medium", "Completed", user),
                new Task("Subnetting & IPv4 Addressing Worksheet", "Computer Networks",
                    "Complete CIDR block allocation exercises.", today.plusDays(8), "Low", "Pending", user),
                new Task("Mid-Semester Exam Preparation: Unit 1 & 2", "Software Engineering",
                    "Revise SDLC models and requirements engineering.",
                    today.plusDays(1), "High", "In Progress", user)
            );
            taskRepository.saveAll(sampleTasks);
        }
        return user;
    }

    @Transactional(readOnly = true)
    public User findById(String userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Please sign in to continue."));
    }
}
