package com.colegio.backend_santateresa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
public class InscripcionController {

    @Autowired
    private InscripcionRepository repositorio;

    // 1. Guardar una nueva solicitud desde contacto.html
    @PostMapping("/api/enviar-datos")
    public ResponseEntity<String> recibirDatosDelFormulario(@ModelAttribute Inscripcion nuevaInscripcion) {
        if (nuevaInscripcion.getEstado() == null || nuevaInscripcion.getEstado().isBlank()) {
            nuevaInscripcion.setEstado("Pendiente");
        }
        repositorio.save(nuevaInscripcion);
        return ResponseEntity.ok("¡Solicitud guardada con éxito en la base de datos!");
    }

    // 2. Listar todas las solicitudes para admin.html
    @GetMapping("/api/inscripciones")
    public List<Inscripcion> obtenerTodasLasInscripciones() {
        return repositorio.findAll();
    }

    // 3. Actualizar el estado de una solicitud (Pendiente / Atendido / No procede)
    @PutMapping("/api/inscripciones/{id}/estado")
    public ResponseEntity<String> actualizarEstado(
            @PathVariable Long id,
            @RequestBody Map<String, String> cuerpo) {

        Optional<Inscripcion> opt = repositorio.findById(id);
        if (opt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        String nuevoEstado = cuerpo.get("estado");
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            return ResponseEntity.badRequest().body("El estado no puede estar vacío.");
        }

        Inscripcion inscripcion = opt.get();
        inscripcion.setEstado(nuevoEstado);
        repositorio.save(inscripcion);

        return ResponseEntity.ok("Estado actualizado a: " + nuevoEstado);
    }
}
