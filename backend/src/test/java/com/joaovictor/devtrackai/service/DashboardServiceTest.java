package com.joaovictor.devtrackai.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DashboardServiceTest {
    @Test
    void shouldBuildDashboardWithRecommendations() {
        DashboardService service = new DashboardService(new DataCatalog());

        var response = service.buildDashboard();

        assertEquals(2, response.activeProjects());
        assertEquals(3, response.openTasks());
        assertEquals(1, response.overdueTasks());
        assertFalse(response.recommendations().isEmpty());
    }
}
