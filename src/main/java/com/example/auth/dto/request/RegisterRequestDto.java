package com.example.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public record RegisterRequestDto(@Email @NotNull String email, @NotNull String password, @NotNull String confirmPassword) {
}
