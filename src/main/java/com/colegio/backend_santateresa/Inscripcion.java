package com.colegio.backend_santateresa;

import jakarta.persistence.*;

@Entity
@Table(name = "inscripciones")
public class Inscripcion {

    // Esto le dice a Postgres que este es el ID (Llave Primaria) y que sea Autoincremental
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Aquí están los mismos campos de tu HTML
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;

    // Aquí está tu Varchar de 300 que pediste
    @Column(length = 300)
    private String solicitud;

    // ==========================================
    // GETTERS Y SETTERS (Para que Java pueda leer y escribir los datos)
    // ==========================================

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getSolicitud() { return solicitud; }
    public void setSolicitud(String solicitud) { this.solicitud = solicitud; }
}