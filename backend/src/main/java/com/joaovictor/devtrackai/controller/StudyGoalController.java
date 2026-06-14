package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.StudyGoalResponse;
import com.joaovictor.devtrackai.repository.StudyGoalRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/study-goals")
public class StudyGoalController {
    private final StudyGoalRepository repository;

    public StudyGoalController(StudyGoalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<StudyGoalResponse> listStudyGoals() {
        return repository.findAll().stream()
                .map(goal -> new StudyGoalResponse(goal.getId().toString(), goal.getTitle(), goal.getProgress(), goal.getStatus()))
                .toList();
    }
}
