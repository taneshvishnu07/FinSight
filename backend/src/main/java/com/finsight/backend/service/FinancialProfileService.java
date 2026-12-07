package com.finsight.backend.service;

import com.finsight.backend.dto.financialprofile.FinancialProfileCreateRequest;
import com.finsight.backend.dto.financialprofile.FinancialProfileResponse;

/**
 * Service contract for the user's financial profile.
 */
public interface FinancialProfileService {

    /**
     * Creates the profile.
     */
    FinancialProfileResponse createProfile(
            FinancialProfileCreateRequest request
    );

    /**
     * Returns the profile.
     */
    FinancialProfileResponse getMyProfile();

    /**
     * Updates the profile.
     */
    FinancialProfileResponse updateProfile(
            FinancialProfileCreateRequest request
    );

    /**
     * Deletes the profile.
     */
    void deleteProfile();
}