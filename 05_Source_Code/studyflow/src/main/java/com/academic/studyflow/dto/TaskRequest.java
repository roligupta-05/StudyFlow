package com.academic.studyflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskRequest(
    @NotBlank @Size(max = 100) String title,
    @NotBlank @Size(max = 120) String subject,
    @Size(max = 2000) String description,
    @NotNull LocalDate dueDate,
    @NotBlank @Pattern(regexp = "Low|Medium|High") String priority,
    @NotBlank @Pattern(regexp = "Pending|In Progress|Completed") String status
) {
}
