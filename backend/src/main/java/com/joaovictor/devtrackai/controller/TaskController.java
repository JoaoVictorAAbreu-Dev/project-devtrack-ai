package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.TaskResponse;
import com.joaovictor.devtrackai.service.TaskService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public List<TaskResponse> listTasks() {
        return taskService.listTasks();
    }
}
