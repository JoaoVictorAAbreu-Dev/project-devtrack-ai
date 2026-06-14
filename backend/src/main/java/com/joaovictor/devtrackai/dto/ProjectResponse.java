package com.joaovictor.devtrackai.dto;

public record ProjectResponse(
        String id,
        String name,
        String focusArea,
        String status,
        int completion
) {
}
