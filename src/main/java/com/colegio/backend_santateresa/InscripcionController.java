package com.colegio.backend_santateresa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

// Le decimos a Spring Boot que esta es una API REST
@RestController
// ¡Magia pura! Permite que Netlify (o tu Live Server) envíe datos sin ser bloqueado por seguridad
@CrossOrigin(origins = "*") 
public class InscripcionController {

    @Autowired
    private InscripcionRepository repositorio;

    // Escuchamos la petición POST que viene de tu formulario HTML
    @PostMapping("/api/enviar-datos")
    public ResponseEntity<String> recibirDatosDelFormulario(@ModelAttribute Inscripcion nuevaInscripcion) {
        
        // 1. Guardamos los datos en PostgreSQL
        repositorio.save(nuevaInscripcion);
        
        // 2. Ya no redirigimos desde aquí. Solo enviamos un mensaje de "Éxito".
        // Tu script de JavaScript en el HTML leerá este "OK" y hará la redirección a index.html
        return ResponseEntity.ok("¡Solicitud guardada con éxito en la base de datos!");
    }
}