package com.joaovictor.devtrackai.repository;

import com.joaovictor.devtrackai.model.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, java.util.UUID> {}
