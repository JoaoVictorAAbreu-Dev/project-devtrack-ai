package com.joaovictor.devtrackai.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "projects")
public class ProjectEntity extends BaseEntity {
    @Column(nullable = false, length = 140)
    private String name;
    @Column(nullable = false, length = 140)
    private String focusArea;
    @Column(nullable = false, length = 40)
    private String status;
    @Column(nullable = false)
    private int completion;

    protected ProjectEntity() {}

    public ProjectEntity(String name, String focusArea, String status, int completion) {
        this.name = name; this.focusArea = focusArea; this.status = status; this.completion = completion;
    }

    public String getName() { return name; }
    public String getFocusArea() { return focusArea; }
    public String getStatus() { return status; }
    public int getCompletion() { return completion; }
}
