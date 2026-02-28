package com.example.auth.dto.request;

import jakarta.validation.constraints.NotNull;


public record RefreshTokenRequestDto(@NotNull String refreshToken) {
}
