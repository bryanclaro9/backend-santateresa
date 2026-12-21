package com.colegio.backend_santateresa;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioAdminRepository adminRepo;

    // Crea el usuario admin por defecto si la tabla está vacía
    @PostConstruct
    public void crearAdminPorDefecto() {
        if (adminRepo.findByUsuario("admin").isEmpty()) {
            UsuarioAdmin admin = new UsuarioAdmin();
            admin.setUsuario("admin");
            admin.setPassword(hashear("SantaTeresa2026*"));
            admin.setPreguntaSeguridad("¿En qué año fue fundada la Escuela Parroquial Santa Teresa?");
            admin.setRespuestaSeguridad(hashear("1940"));
            adminRepo.save(admin);
        }
    }

    // 1. Iniciar sesión
    @PostMapping("/login")
    public ResponseEntity> login(@RequestBody Map<String, String> body) {
        String usuario = body.getOrDefault("usuario", "").trim().toLowerCase();
        String password = body.getOrDefault("password", "");

        Optional<UsuarioAdmin> opt = adminRepo.findByUsuario(usuario);
        if (opt.isEmpty() || !opt.get().getPassword().equals(hashear(password))) {
            return ResponseEntity.status(401).body(Map.of("error", "Usuario o contraseña incorrectos."));
        }

        return ResponseEntity.ok(Map.of(
                "mensaje", "Acceso concedido",
                "usuario", opt.get().getUsuario()
        ));
    }

    // 2. Obtener pregunta de seguridad para recuperación
    @PostMapping("/recuperar/pregunta")
    public ResponseEntity> obtenerPregunta(@RequestBody Map<String, String> body) {
        String usuario = body.getOrDefault("usuario", "").trim().toLowerCase();

        Optional<UsuarioAdmin> opt = adminRepo.findByUsuario(usuario);
        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Usuario no encontrado."));
        }

        return ResponseEntity.ok(Map.of("pregunta", opt.get().getPreguntaSeguridad()));
    }

    // 3. Verificar respuesta y cambiar la contraseña
    @PostMapping("/recuperar/resetear")
    public ResponseEntity> resetearPassword(@RequestBody Map<String, String> body) {
        String usuario = body.getOrDefault("usuario", "").trim().toLowerCase();
        String respuesta = body.getOrDefault("respuesta", "").trim().toLowerCase();
        String nuevaPassword = body.getOrDefault("nuevaPassword", "");

        if (nuevaPassword.length() < 6) {
            return ResponseEntity.badRequest().body(Map.of("error", "La nueva clave debe tener al menos 6 caracteres."));
        }

        Optional<UsuarioAdmin> opt = adminRepo.findByUsuario(usuario);
        if (opt.isEmpty()) {
            return ResponseEntity.status(404).body(Map.of("error", "Usuario no encontrado."));
        }

        UsuarioAdmin admin = opt.get();
        if (!admin.getRespuestaSeguridad().equals(hashear(respuesta))) {
            return ResponseEntity.status(401).body(Map.of("error", "Respuesta de seguridad incorrecta."));
        }

        admin.setPassword(hashear(nuevaPassword));
        adminRepo.save(admin);

        return ResponseEntity.ok(Map.of("mensaje", "Contraseña actualizada correctamente."));
    }

    private String hashear(String texto) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al cifrar datos", e);
        }
    }
}
