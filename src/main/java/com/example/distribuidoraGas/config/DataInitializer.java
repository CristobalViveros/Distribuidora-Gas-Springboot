package com.example.distribuidoraGas.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.distribuidoraGas.model.Rol;
import com.example.distribuidoraGas.model.Usuario;
import com.example.distribuidoraGas.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByEmail("admin@elvolcan.cl")) {
            usuarioRepository.save(new Usuario(null, "Administrador", "admin@elvolcan.cl",
                    passwordEncoder.encode("volcan2026"), "912345678", "Chillán", Rol.ADMIN));
        }
        if (!usuarioRepository.existsByEmail("cliente@elvolcan.cl")) {
            usuarioRepository.save(new Usuario(null, "Cliente Demo", "cliente@elvolcan.cl",
                    passwordEncoder.encode("cliente2026"), "987654321", "Chillán", Rol.USER));
        }
    }
}