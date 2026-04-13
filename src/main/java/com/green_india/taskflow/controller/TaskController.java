package com.green_india.taskflow.controller;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;

import com.green_india.taskflow.entity.Task;
import com.green_india.taskflow.model.TaskBody;
import com.green_india.taskflow.model.UpdateTaskBody;
import com.green_india.taskflow.service.TaskService;

import jakarta.validation.Valid;

@RestController
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    private UUID extractUserId() {
        UsernamePasswordAuthenticationToken auth =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        return UUID.fromString((String) auth.getCredentials());
    }

    @GetMapping("/projects/{id}/tasks")
    public ResponseEntity<Page<Task>> listTasks(
            @PathVariable UUID id,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) UUID assignee,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {
        log.info("List tasks request for projectId: {}", id);
        Page<Task> tasks = taskService.listTasks(id, status, assignee, page, limit);
        log.info("Returning {} tasks for projectId: {}", tasks.getTotalElements(), id);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/projects/{id}/tasks")
    public ResponseEntity<Task> createTask(
            @PathVariable UUID id,
            @Valid @RequestBody TaskBody body) {
        log.info("Create task request for projectId: {}", id);
        UUID userId = extractUserId();
        Task task = taskService.createTask(id, body, userId);
        log.info("Task created with id: {}", task.getId());
        return ResponseEntity.status(201).body(task);
    }

    @PatchMapping("/tasks/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable UUID id,
            @RequestBody UpdateTaskBody body) {
        log.info("Update task request for taskId: {}", id);
        UUID userId = extractUserId();
        Task task = taskService.updateTask(id, body, userId);
        log.info("Task updated with id: {}", id);
        return ResponseEntity.ok(task);
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID id) {
        log.info("Delete task request for taskId: {}", id);
        UUID userId = extractUserId();
        taskService.deleteTask(id, userId);
        log.info("Task deleted with id: {}", id);
        return ResponseEntity.noContent().build();
    }
}
