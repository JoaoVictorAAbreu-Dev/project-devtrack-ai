package com.joaovictor.devtrackai.service;

import com.joaovictor.devtrackai.dto.ProjectResponse;
import com.joaovictor.devtrackai.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<ProjectResponse> listProjects() {
        return repository.findAll().stream()
                .map(project -> new ProjectResponse(project.getId().toString(), project.getName(), project.getFocusArea(), project.getStatus(), project.getCompletion()))
                .toList();
    }
}
