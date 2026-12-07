package com.finsight.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialProfile;
import com.finsight.backend.entity.StudentDetails;

/**
 * Database access for student details.
 */
public interface StudentDetailsRepository extends JpaRepository<StudentDetails, Long> {

    /**
     * Finds the student details of a profile.
     */
    Optional<StudentDetails> findByFinancialProfile(FinancialProfile financialProfile);

}