package com.joaovictor.devtrackai.controller;

import com.joaovictor.devtrackai.dto.WeeklySummaryResponse;
import com.joaovictor.devtrackai.service.WeeklySummaryService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weekly-summary")
public class WeeklySummaryController {
    private final WeeklySummaryService weeklySummaryService;

    public WeeklySummaryController(WeeklySummaryService weeklySummaryService) {
        this.weeklySummaryService = weeklySummaryService;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public WeeklySummaryResponse getWeeklySummary() {
        return weeklySummaryService.buildWeeklySummary();
    }
}
