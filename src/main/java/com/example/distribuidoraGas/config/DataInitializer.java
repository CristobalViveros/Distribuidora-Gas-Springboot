package com.example.distribuidoraGas.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.distribuidoraGas.model.Producto;
import com.example.distribuidoraGas.model.Rol;
import com.example.distribuidoraGas.model.Usuario;
import com.example.distribuidoraGas.repository.ProductoRepository;
import com.example.distribuidoraGas.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        crearUsuarios();
        crearProductos();
    }

    private void crearUsuarios() {
        if (!usuarioRepository.existsByEmail("admin@elvolcan.cl")) {
            usuarioRepository.save(new Usuario(null, "Administrador", "admin@elvolcan.cl",
                    passwordEncoder.encode("volcan2026"), "912345678", "Chillán", Rol.ADMIN));
        }
        if (!usuarioRepository.existsByEmail("cliente@elvolcan.cl")) {
            usuarioRepository.save(new Usuario(null, "Cliente Demo", "cliente@elvolcan.cl",
                    passwordEncoder.encode("cliente2026"), "987654321", "Chillán", Rol.USER));
        }
    }

    private void crearProductos() {
        if (productoRepository.count() > 0) {
            return;
        }
        productoRepository.saveAll(List.of(
            producto("Cilindro 5 kg", "Cilindro de gas", 5, 9990,
                "Formato liviano para consumos puntuales y espacios reducidos.",
                "/img/cilindro5kg.jpg", "Cilindro de gas de 5 kilogramos"),
            producto("Cilindro 11 kg", "Cilindro de gas", 11, 15990,
                "Una alternativa práctica para las necesidades cotidianas del hogar.",
                "/img/cilindro11kg.jpg", "Cilindro de gas de 11 kilogramos"),
            producto("Cilindro 15 kg", "Cilindro de gas", 15, 19990,
                "Más capacidad para acompañar el uso frecuente en casa.",
                "/img/cilindro15kg.jpg", "Cilindro de gas de 15 kilogramos"),
            producto("Cilindro 45 kg", "Cilindro de gas", 45, 55990,
                "Formato de mayor capacidad para hogares y pequeños negocios.",
                "/img/cilindro45kg.jpg", "Cilindro de gas de 45 kilogramos"),
            producto("Regulador de gas", "Accesorio", null, 5590,
                "Regulador profesional para gas licuado.",
                "/img/ReguladorGas.jpg", "Regulador profesional de gas licuado El Volcán"),
            producto("Llavero El Volcán", "Promocional", null, 2990,
                "Llavero con el emblema de Distribuidora El Volcán.",
                "/img/llavero.jpg", "Llavero con el logotipo de El Volcán"),
            producto("Calendario de pared 2027", "Promocional", null, 1990,
                "Calendario corporativo de pared con identidad El Volcán.",
                "/img/calendario.jpg", "Calendario de pared corporativo El Volcán para 2027"),
            producto("Peluche El Volcán", "Promocional", null, 6990,
                "Peluche de la mascota de Distribuidora El Volcán.",
                "/img/peluche.jpg", "Peluche azul y naranja de El Volcán")
        ));
    }

    private Producto producto(String nombre, String categoria, Integer kilos, int precio,
                              String descripcion, String imagen, String alt) {
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCategoria(categoria);
        p.setCapacidadKg(kilos);
        p.setPrecio(precio);
        p.setDescripcion(descripcion);
        p.setImagen(imagen);
        p.setAlt(alt);
        return p;
    }
}

