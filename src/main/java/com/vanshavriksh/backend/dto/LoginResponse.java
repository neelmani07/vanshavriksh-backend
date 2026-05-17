package com.vanshavriksh.backend.dto;

public record LoginResponse(String accessToken, String tokenType, long expiresInSeconds) {
}
