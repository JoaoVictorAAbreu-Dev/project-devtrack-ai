package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.ProjectResponse;
import com.joaovictor.devtrackai.service.ProjectService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<ProjectResponse> listProjects() {
        return projectService.listProjects();
    }
}
