package com.joaovictor.devtrackai.dto;

public record TaskResponse(
        String id,
        String title,
        String projectName,
        String priority,
        String dueDate,
        String status
) {
}
