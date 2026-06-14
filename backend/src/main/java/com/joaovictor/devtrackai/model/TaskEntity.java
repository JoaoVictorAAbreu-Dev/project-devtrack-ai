package com.joaovictor.devtrackai.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class TaskEntity extends BaseEntity {
    @Column(nullable = false, length = 180)
    private String title;
    @Column(nullable = false)
    private String projectName;
    @Column(nullable = false, length = 40)
    private String priority;
    @Column(nullable = false)
    private LocalDate dueDate;
    @Column(nullable = false, length = 40)
    private String status;

    protected TaskEntity() {}

    public TaskEntity(String title, String projectName, String priority, LocalDate dueDate, String status) {
        this.title = title; this.projectName = projectName; this.priority = priority; this.dueDate = dueDate; this.status = status;
    }

    public String getTitle() { return title; }
    public String getProjectName() { return projectName; }
    public String getPriority() { return priority; }
    public LocalDate getDueDate() { return dueDate; }
    public String getStatus() { return status; }
}
