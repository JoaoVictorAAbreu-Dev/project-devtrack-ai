package com.joaovictor.devtrackai.repository;

import com.joaovictor.devtrackai.model.ProjectEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProjectRepositoryTest {
    @Autowired
    ProjectRepository repository;

    @Test
    void shouldPersistAndReadProject() {
        var saved = repository.save(new ProjectEntity("DevTrack AI", "Productivity platform", "Active", 82));

        assertThat(repository.findById(saved.getId())).isPresent();
        assertThat(repository.count()).isEqualTo(1);
    }
}
