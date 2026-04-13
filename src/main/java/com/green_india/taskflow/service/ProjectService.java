package com.green_india.taskflow.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.green_india.taskflow.entity.Task;
import com.green_india.taskflow.entity.Projects;
import com.green_india.taskflow.exception.ForbiddenException;
import com.green_india.taskflow.exception.ResourceNotFoundException;
import com.green_india.taskflow.model.ProjectBody;
import com.green_india.taskflow.model.ProjectStats;
import com.green_india.taskflow.model.UpdateProjectBody;
import com.green_india.taskflow.repository.ProjectRepository;
import com.green_india.taskflow.repository.TaskRepository;

@Service
public class ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectService.class);

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;

    ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
    }

    public List<Projects> listProjects(UUID userId) {
        log.debug("listProjects request - userId: {}", userId);
        return projectRepository.findByOwnerId(userId);
    }

    public Projects createProject(ProjectBody body, UUID userId) {
        log.debug("createProject request - name: {}, userId: {}", body.getName(), userId);
        Projects project = new Projects();
        project.setName(body.getName());
        project.setDescription(body.getDescription());
        project.setOwnerId(userId);
        project.setCreatedAt(LocalDateTime.now());
        Projects saved = projectRepository.save(project);
        log.info("Project created with id: {}", saved.getId());
        return saved;
    }

    public Projects getProject(UUID projectId) {
        log.debug("getProject request - projectId: {}", projectId);
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));
    }

    public Projects updateProject(UUID projectId, UpdateProjectBody body, UUID userId) {
        log.debug("updateProject request - projectId: {}, name: {}, description: {}", projectId, body.getName(), body.getDescription());
        Projects project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));

        if (!project.getOwnerId().equals(userId)) {
            throw new ForbiddenException("forbidden");
        }

        if (body.getName() != null) project.setName(body.getName());
        if (body.getDescription() != null) project.setDescription(body.getDescription());

        Projects updated = projectRepository.save(project);
        log.info("Project updated with id: {}", updated.getId());
        return updated;
    }

    public void deleteProject(UUID projectId, UUID userId) {
        log.debug("deleteProject request - projectId: {}, userId: {}", projectId, userId);
        Projects project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));

        if (!project.getOwnerId().equals(userId)) {
            throw new ForbiddenException("forbidden");
        }

        projectRepository.delete(project);
        log.info("Project deleted with id: {}", projectId);
    }

    public ProjectStats getProjectStats(UUID projectId) {
        log.debug("getProjectStats request - projectId: {}", projectId);

        projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("project not found"));

        List<Task> tasks = taskRepository.findByProjectId(projectId);

        Map<String, Long> byStatus = new HashMap<>();
        Map<String, Long> byAssignee = new HashMap<>();

        for (Task task : tasks) {
            byStatus.merge(task.getStatus().name(), 1L, Long::sum);
            if (task.getAssigneeId() != null) {
                byAssignee.merge(task.getAssigneeId().toString(), 1L, Long::sum);
            }
        }

        ProjectStats stats = new ProjectStats();
        stats.setByStatus(byStatus);
        stats.setByAssignee(byAssignee);
        log.debug("getProjectStats response - projectId: {}, byStatus: {}, byAssignee: {}", projectId, byStatus, byAssignee);
        log.info("Stats fetched for projectId: {}", projectId);
        return stats;
    }
}
