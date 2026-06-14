package com.joaovictor.devtrackai.repository;

import com.joaovictor.devtrackai.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, java.util.UUID> {
    Optional<UserAccount> findByUsername(String username);
}
