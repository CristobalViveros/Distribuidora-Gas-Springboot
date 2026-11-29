package com.example.distribuidoraGas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @NotBlank @Size(min = 4, max = 60) String nombre,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8) String password,
        @Size(max = 9) String telefono,
        @Size(max = 50) String comuna) {
}