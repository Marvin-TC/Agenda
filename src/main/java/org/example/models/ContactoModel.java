package org.example.models;

import java.time.LocalDateTime;

public class ContactoModel {
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private boolean activo;
    private LocalDateTime fechaDeBaja;
    private String numeroTelefonico;

    // Constructor vacío
    public ContactoModel() {
    }

    // Constructor con parámetros
    public ContactoModel(int id, String nombre, String apellido, String correo,
                        boolean activo, LocalDateTime fechaDeBaja, String numeroTelefonico) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.activo = activo;
        this.fechaDeBaja = fechaDeBaja;
        this.numeroTelefonico = numeroTelefonico;
    }



    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }


    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public LocalDateTime getFechaDeBaja() {
        return fechaDeBaja;
    }

    public void setFechaDeBaja(LocalDateTime fechaDeBaja) {
        this.fechaDeBaja = fechaDeBaja;
    }

    public void setNumeroTelefonico(String numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }
}