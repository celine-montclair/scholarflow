package com.celine.scholarflow.auth;

public record LoginRequest(

        String email,
        String password

) {
}