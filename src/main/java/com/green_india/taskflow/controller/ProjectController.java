package com.green_india.taskflow.controller;

import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.green_india.taskflow.entity.Projects;
import com.green_india.taskflow.model.ProjectBody;
import com.green_india.taskflow.model.ProjectStats;
import com.green_india.taskflow.model.UpdateProjectBody;
import com.green_india.taskflow.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private static final Logger log = LoggerFactory.getLogger(ProjectController.class);

    private final ProjectService projectService;

    ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    private UUID extractUserId() {
        UsernamePasswordAuthenticationToken auth =
                (UsernamePasswordAuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
        return UUID.fromString((String) auth.getCredentials());
    }

    @GetMapping
    public ResponseEntity<List<Projects>> listProjects() {
        log.info("List projects request received");
        UUID userId = extractUserId();
        List<Projects> projects = projectService.listProjects(userId);
        log.info("Returning {} projects for userId: {}", projects.size(), userId);
        return ResponseEntity.ok(projects);
    }

    @PostMapping
    public ResponseEntity<Projects> createProject(@Valid @RequestBody ProjectBody body) {
        log.info("Create project request received");
        UUID userId = extractUserId();
        Projects project = projectService.createProject(body, userId);
        log.info("Project created with id: {}", project.getId());
        return ResponseEntity.status(201).body(project);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Projects> getProject(@PathVariable UUID id) {
        log.info("Get project request received for id: {}", id);
        Projects project = projectService.getProject(id);
        return ResponseEntity.ok(project);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Projects> updateProject(@PathVariable UUID id,
                                                   @RequestBody UpdateProjectBody body) {
        log.info("Update project request received for id: {}", id);
        UUID userId = extractUserId();
        Projects project = projectService.updateProject(id, body, userId);
        log.info("Project updated with id: {}", id);
        return ResponseEntity.ok(project);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable UUID id) {
        log.info("Delete project request received for id: {}", id);
        UUID userId = extractUserId();
        projectService.deleteProject(id, userId);
        log.info("Project deleted with id: {}", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<ProjectStats> getProjectStats(@PathVariable UUID id) {
        log.info("Get stats request for projectId: {}", id);
        ProjectStats stats = projectService.getProjectStats(id);
        return ResponseEntity.ok(stats);
    }
}
