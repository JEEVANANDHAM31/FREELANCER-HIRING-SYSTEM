package com.examly.springapp.controller;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // ✅ Only CLIENTS can create projects
    @PreAuthorize("hasRole('CLIENT')")
    @PostMapping
    public ResponseEntity<?> createProject(@Valid @RequestBody Project project) {
        Project saved = projectService.createProject(project);
        return ResponseEntity.status(201).body(saved);
    }

    // ✅ Public - anyone can browse projects
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    // ✅ Public - anyone can view specific project
    @GetMapping("/{id}")
    public ResponseEntity<?> getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> {
                    Map<String, String> error = new HashMap<>();
                    error.put("message", "Project not found with ID: " + id);
                    return ResponseEntity.status(404).body(error);
                });
    }

    // ✅ Only project owner (CLIENT) or ADMIN can update
    @PreAuthorize("hasRole('CLIENT') or hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProject(@PathVariable Long id, @Valid @RequestBody Project updatedProject) {
        Optional<Project> updated = projectService.updateProject(id, updatedProject);
        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("message", "Project not found with ID: " + id);
            return ResponseEntity.status(404).body(error);
        }
    }

    // ✅ Only project owner (CLIENT) or ADMIN can delete
    @PreAuthorize("hasRole('CLIENT') or hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable Long id) {
        boolean deleted = projectService.deleteProject(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Project deleted successfully"));
        } else {
            return ResponseEntity.status(404).body(Map.of("message", "Project not found with ID: " + id));
        }
    }
}