package com.example.distribuidoraGas.dto;

public record AuthResponse(
        String token,
        String nombre,
        String email,
        String rol) {
}