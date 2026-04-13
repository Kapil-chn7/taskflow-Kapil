package com.green_india.taskflow.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.green_india.taskflow.entity.Task;
import com.green_india.taskflow.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    Page<Task> findByProjectId(UUID projectId, Pageable pageable);
    Page<Task> findByProjectIdAndStatus(UUID projectId, TaskStatus status, Pageable pageable);
    Page<Task> findByProjectIdAndAssigneeId(UUID projectId, UUID assigneeId, Pageable pageable);
    Page<Task> findByProjectIdAndStatusAndAssigneeId(UUID projectId, TaskStatus status, UUID assigneeId, Pageable pageable);

    List<Task> findByProjectId(UUID projectId);
    long countByProjectIdAndStatus(UUID projectId, String status);
    long countByProjectIdAndAssigneeId(UUID projectId, UUID assigneeId);
}
