package com.finsight.backend.service;

import com.finsight.backend.dto.auth.LoginRequest;
import com.finsight.backend.dto.auth.ChangePasswordRequest;
import com.finsight.backend.dto.auth.LoginResponse;
import com.finsight.backend.dto.auth.RegisterRequest;

/**
 * Service contract for registration, login and password change.
 */
public interface AuthService {

    /**
     * Creates a user account.
     */
    void register(RegisterRequest request);

    /**
     * Checks credentials and returns a token.
     */
    LoginResponse login(LoginRequest request);

    /**
     * Changes the logged-in user's password.
     */
    void changePassword(ChangePasswordRequest request);

}