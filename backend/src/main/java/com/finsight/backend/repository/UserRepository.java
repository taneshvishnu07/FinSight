package com.finsight.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.User;

/**
 * Database access for users.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a user by email, which is the login name.
     */
    Optional<User> findByEmail(String email);

    /**
     * True when an account with this email already exists.
     */
    boolean existsByEmail(String email);

}