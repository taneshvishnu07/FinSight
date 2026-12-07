package com.finsight.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialProfile;
import com.finsight.backend.entity.User;

/**
 * Database access for financial profiles.
 */
public interface FinancialProfileRepository extends JpaRepository<FinancialProfile, Long> {

    /**
     * Finds the profile that belongs to a user.
     */
    Optional<FinancialProfile> findByUser(User user);

}