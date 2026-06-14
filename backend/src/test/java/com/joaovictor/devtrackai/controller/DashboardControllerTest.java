package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.DashboardResponse;
import com.joaovictor.devtrackai.service.DashboardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DashboardController.class)
class DashboardControllerTest {
    @Autowired
    MockMvc mockMvc;

    @MockBean
    DashboardService dashboardService;

    @Test
    @WithMockUser
    void shouldReturnDashboard() throws Exception {
        given(dashboardService.buildDashboard()).willReturn(new DashboardResponse(2, 3, 1, 2, List.of("Keep focus")));

        mockMvc.perform(get("/api/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activeProjects").value(2))
                .andExpect(jsonPath("$.recommendations[0]").value("Keep focus"));
    }
}
