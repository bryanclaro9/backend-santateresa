package com.colegio.backend_santateresa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
    // ¡Literalmente esto se queda vacío! 
    // Spring Boot ya sabe hacer los INSERT, SELECT, UPDATE y DELETE por ti.
}