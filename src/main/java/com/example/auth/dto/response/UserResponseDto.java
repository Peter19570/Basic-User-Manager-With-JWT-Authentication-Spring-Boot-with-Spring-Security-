package com.example.auth.dto.response;

import java.time.Instant;

public record UserResponseDto(Long id, String email, Instant createdAt) {
}
