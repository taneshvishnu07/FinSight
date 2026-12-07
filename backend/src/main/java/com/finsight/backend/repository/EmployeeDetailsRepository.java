package com.finsight.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.EmployeeDetails;
import com.finsight.backend.entity.FinancialProfile;

/**
 * Database access for employee details.
 */
public interface EmployeeDetailsRepository extends JpaRepository<EmployeeDetails, Long> {

    /**
     * Finds the employee details of a profile.
     */
    Optional<EmployeeDetails> findByFinancialProfile(FinancialProfile financialProfile);

}