package com.joaovictor.devtrackai.dto;

import java.util.List;

public record WeeklySummaryResponse(int plannedHours, int focusedHours, int completionRate, List<String> wins, List<String> nextActions) {}
