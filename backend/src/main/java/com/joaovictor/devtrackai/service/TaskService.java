package com.joaovictor.devtrackai.service;

import com.joaovictor.devtrackai.dto.TaskResponse;
import com.joaovictor.devtrackai.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskResponse> listTasks() {
        return repository.findAll().stream()
                .map(task -> new TaskResponse(task.getId().toString(), task.getTitle(), task.getProjectName(), task.getPriority(), task.getDueDate().toString(), task.getStatus()))
                .toList();
    }
}
