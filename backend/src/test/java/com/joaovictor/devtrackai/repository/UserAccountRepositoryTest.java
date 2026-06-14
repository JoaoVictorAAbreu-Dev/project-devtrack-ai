package com.joaovictor.devtrackai.repository;

import com.joaovictor.devtrackai.model.UserAccount;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserAccountRepositoryTest {
    @Autowired
    UserAccountRepository repository;

    @Test
    void shouldFindUserByUsername() {
        repository.save(new UserAccount("devtrack.admin", "hash", "DevTrack Admin", "ADMIN"));

        assertThat(repository.findByUsername("devtrack.admin")).isPresent();
    }
}
