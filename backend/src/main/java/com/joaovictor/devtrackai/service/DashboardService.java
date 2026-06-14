package com.joaovictor.devtrackai.service;

import com.joaovictor.devtrackai.dto.DashboardResponse;
import com.joaovictor.devtrackai.repository.ProjectRepository;
import com.joaovictor.devtrackai.repository.StudyGoalRepository;
import com.joaovictor.devtrackai.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final StudyGoalRepository studyGoalRepository;

    public DashboardService(ProjectRepository projectRepository, TaskRepository taskRepository, StudyGoalRepository studyGoalRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.studyGoalRepository = studyGoalRepository;
    }

    public DashboardResponse buildDashboard() {
        int activeProjects = (int) projectRepository.findAll().stream()
                .filter(project -> "Active".equalsIgnoreCase(project.getStatus()))
                .count();
        int openTasks = (int) taskRepository.findAll().stream().filter(task -> !"Done".equalsIgnoreCase(task.getStatus())).count();
        int overdueTasks = (int) taskRepository.findAll().stream().filter(task -> "Overdue".equalsIgnoreCase(task.getStatus())).count();
        int studyGoalsInProgress = (int) studyGoalRepository.findAll().stream().filter(goal -> "In Progress".equalsIgnoreCase(goal.getStatus())).count();
        List<String> recommendations = List.of(
                overdueTasks > 0 ? "Resolver as tarefas vencidas antes de iniciar novas frentes." : "Manter a cadência atual de execução.",
                openTasks > 4 ? "Reduzir o WIP para evitar troca excessiva de contexto." : "Carteira de tarefas controlada.",
                studyGoalsInProgress < 2 ? "Adicionar uma meta de estudo curta para manter consistência." : "Boa distribuição entre entrega e estudo."
        );
        return new DashboardResponse(activeProjects, openTasks, overdueTasks, studyGoalsInProgress, recommendations);
    }
}
