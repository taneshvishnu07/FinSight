package com.finsight.backend.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Response after login: the JWT, user details and profileCompleted, which tells the frontend
 * whether to open the profile page first.
 */
@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private Long userId;
    private String fullName;
    private String email;
    private boolean profileCompleted;

}