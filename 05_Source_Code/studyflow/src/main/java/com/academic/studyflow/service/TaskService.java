package com.academic.studyflow.service;

import com.academic.studyflow.dto.TaskRequest;
import com.academic.studyflow.model.Task;
import com.academic.studyflow.model.User;
import com.academic.studyflow.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final AuthService authService;

    public TaskService(TaskRepository taskRepository, AuthService authService) {
        this.taskRepository = taskRepository;
        this.authService = authService;
    }

    @Transactional(readOnly = true)
    public List<Task> list(String userId) {
        return taskRepository.findAllByUser_UserIdOrderByDueDateAsc(userId);
    }

    @Transactional
    public Task create(String userId, TaskRequest request) {
        User user = authService.findById(userId);
        return taskRepository.save(new Task(
            request.title().trim(),
            request.subject().trim(),
            cleanDescription(request.description()),
            request.dueDate(),
            request.priority(),
            request.status(),
            user
        ));
    }

    @Transactional
    public Task update(String userId, String taskId, TaskRequest request) {
        Task task = findOwnedTask(userId, taskId);
        task.update(
            request.title().trim(),
            request.subject().trim(),
            cleanDescription(request.description()),
            request.dueDate(),
            request.priority(),
            request.status()
        );
        return task;
    }

    @Transactional
    public void delete(String userId, String taskId) {
        taskRepository.delete(findOwnedTask(userId, taskId));
    }

    private Task findOwnedTask(String userId, String taskId) {
        return taskRepository.findByTaskIdAndUser_UserId(taskId, userId)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Task not found."));
    }

    private String cleanDescription(String description) {
        return description == null || description.isBlank() ? null : description.trim();
    }
}
