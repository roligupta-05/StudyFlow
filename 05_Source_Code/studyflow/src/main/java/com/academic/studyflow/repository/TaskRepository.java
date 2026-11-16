package com.academic.studyflow.repository;

import com.academic.studyflow.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, String> {
    List<Task> findAllByUser_UserIdOrderByDueDateAsc(String userId);

    Optional<Task> findByTaskIdAndUser_UserId(String taskId, String userId);

    boolean existsByUser_UserId(String userId);
}
