package com.joaovictor.devtrackai.repository;

import com.joaovictor.devtrackai.model.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<TaskEntity, java.util.UUID> {}
