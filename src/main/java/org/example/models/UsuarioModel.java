package org.example.models;

import java.time.LocalDateTime;

public class UsuarioModel {

    private Long id;
    private String nombres;
    private String apellidos;
    private String correo;
    private String passwordHash;
    private LocalDateTime fechaCreacion;
    private Boolean estado;

    public UsuarioModel(Long id, String nombre, String apellido, String correo, String passwordHash, LocalDateTime fechaCreacion, Boolean estado) {
        this.id = id;
        this.nombres = nombre;
        this.apellidos = apellido;
        this.correo = correo;
        this.passwordHash = passwordHash;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public UsuarioModel() {
    }

    //getters

    public Long getId() {
        return id;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public Boolean getEstado() {
        return estado;
    }
    //setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}
