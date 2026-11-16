package com.academic.studyflow.controller;

import com.academic.studyflow.dto.TaskRequest;
import com.academic.studyflow.dto.TaskResponse;
import com.academic.studyflow.service.TaskService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.academic.studyflow.controller.AuthController.sessionUserId;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskResponse> list(HttpSession session) {
        return taskService.list(sessionUserId(session)).stream().map(TaskResponse::from).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(HttpSession session, @Valid @RequestBody TaskRequest request) {
        return TaskResponse.from(taskService.create(sessionUserId(session), request));
    }

    @PutMapping("/{taskId}")
    public TaskResponse update(HttpSession session, @PathVariable String taskId,
                              @Valid @RequestBody TaskRequest request) {
        return TaskResponse.from(taskService.update(sessionUserId(session), taskId, request));
    }

    @DeleteMapping("/{taskId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(HttpSession session, @PathVariable String taskId) {
        taskService.delete(sessionUserId(session), taskId);
    }
}
