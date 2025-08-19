package co.telefonica.dummyjsonauth.auth.dto;

public record LoginRequest(
        String username,
        String password
) {}
