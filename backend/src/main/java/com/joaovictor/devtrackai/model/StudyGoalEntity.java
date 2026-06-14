package com.joaovictor.devtrackai.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "study_goals")
public class StudyGoalEntity extends BaseEntity {
    @Column(nullable = false, length = 180)
    private String title;
    @Column(nullable = false)
    private int progress;
    @Column(nullable = false, length = 40)
    private String status;

    protected StudyGoalEntity() {}
    public StudyGoalEntity(String title, int progress, String status) {
        this.title = title; this.progress = progress; this.status = status;
    }
    public String getTitle() { return title; }
    public int getProgress() { return progress; }
    public String getStatus() { return status; }
}
