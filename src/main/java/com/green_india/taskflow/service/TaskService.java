package com.green_india.taskflow.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.green_india.taskflow.entity.Task;
import com.green_india.taskflow.entity.TaskPriority;
import com.green_india.taskflow.entity.TaskStatus;
import com.green_india.taskflow.exception.ForbiddenException;
import com.green_india.taskflow.exception.ResourceNotFoundException;
import com.green_india.taskflow.model.TaskBody;
import com.green_india.taskflow.model.UpdateTaskBody;
import com.green_india.taskflow.repository.ProjectRepository;
import com.green_india.taskflow.repository.TaskRepository;

@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;

    TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    public Page<Task> listTasks(UUID projectId, String status, UUID assigneeId, int page, int limit) {
        log.debug("listTasks request - projectId: {}, status: {}, assigneeId: {}, page: {}, limit: {}", projectId, status, assigneeId, page, limit);

        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));

        Pageable pageable = PageRequest.of(page, limit);

        if (status != null && assigneeId != null) {
            return taskRepository.findByProjectIdAndStatusAndAssigneeId(projectId, TaskStatus.valueOf(status), assigneeId, pageable);
        } else if (status != null) {
            return taskRepository.findByProjectIdAndStatus(projectId, TaskStatus.valueOf(status), pageable);
        } else if (assigneeId != null) {
            return taskRepository.findByProjectIdAndAssigneeId(projectId, assigneeId, pageable);
        }
        return taskRepository.findByProjectId(projectId, pageable);
    }

    public Task createTask(UUID projectId, TaskBody body, UUID userId) {
        log.debug("createTask request - projectId: {}, title: {}, priority: {}, assigneeId: {}", projectId, body.getTitle(), body.getPriority(), body.getAssigneeId());

        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));

        Task task = new Task();
        task.setTitle(body.getTitle());
        task.setDescription(body.getDescription());
        task.setProjectId(projectId);
        task.setAssigneeId(body.getAssigneeId());
        task.setDueDate(body.getDueDate());
        task.setStatus(TaskStatus.todo);
        task.setPriority(body.getPriority() != null ? TaskPriority.valueOf(body.getPriority()) : TaskPriority.medium);
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        Task saved = taskRepository.save(task);
        log.info("Task created with id: {}", saved.getId());
        return saved;
    }

    public Task updateTask(UUID taskId, UpdateTaskBody body, UUID userId) {
        log.debug("updateTask request - taskId: {}, status: {}, priority: {}, assigneeId: {}, dueDate: {}", taskId, body.getStatus(), body.getPriority(), body.getAssigneeId(), body.getDueDate());

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("task not found"));

        if (body.getTitle() != null) task.setTitle(body.getTitle());
        if (body.getDescription() != null) task.setDescription(body.getDescription());
        if (body.getStatus() != null) task.setStatus(TaskStatus.valueOf(body.getStatus()));
        if (body.getPriority() != null) task.setPriority(TaskPriority.valueOf(body.getPriority()));
        if (body.getAssigneeId() != null) task.setAssigneeId(body.getAssigneeId());
        if (body.getDueDate() != null) task.setDueDate(body.getDueDate());
        task.setUpdatedAt(LocalDateTime.now());
        log.debug("updateTask response - taskId: {}, status: {}, priority: {}", taskId, task.getStatus(), task.getPriority());
        Task updated = taskRepository.save(task);
        log.info("Task updated with id: {}", taskId);
        return updated;
    }

    public void deleteTask(UUID taskId, UUID userId) {
        log.debug("deleteTask request - taskId: {}, userId: {}", taskId, userId);

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("task not found"));

        boolean isProjectOwner = projectRepository.findById(task.getProjectId())
                .map(p -> p.getOwnerId().equals(userId))
                .orElse(false);

        if (!isProjectOwner) {
            throw new ForbiddenException("forbidden");
        }

        taskRepository.delete(task);
        log.info("Task deleted with id: {}", taskId);
    }
}
