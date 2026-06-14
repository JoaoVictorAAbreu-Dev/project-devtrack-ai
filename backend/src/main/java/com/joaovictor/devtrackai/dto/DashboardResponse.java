package com.joaovictor.devtrackai.dto;

import java.util.List;

public record DashboardResponse(
        int activeProjects,
        int openTasks,
        int overdueTasks,
        int studyGoalsInProgress,
        List<String> recommendations
) {
}
