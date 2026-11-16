package com.academic.studyflow.dto;

import com.academic.studyflow.model.Task;

import java.time.LocalDate;

public record TaskResponse(
    String taskId,
    String userId,
    String title,
    String subject,
    String description,
    LocalDate dueDate,
    String priority,
    String status
) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(
            task.getTaskId(),
            task.getUser().getUserId(),
            task.getTitle(),
            task.getSubject(),
            task.getDescription(),
            task.getDueDate(),
            task.getPriority(),
            task.getStatus()
        );
    }
}
