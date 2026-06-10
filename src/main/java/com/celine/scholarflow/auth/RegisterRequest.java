package com.celine.scholarflow.auth;

import com.celine.scholarflow.user.UserRole;

public record RegisterRequest(
        String name,
        String email,
        String password,
        UserRole role
) {
}