package org.example.models;

public class CategoriaModel {
    private int idCategoria;
    private String nombreCategoria;

    // Constructor vacío
    public CategoriaModel() {
    }

    // Constructor con parámetros
    public CategoriaModel(int idCategoria, String nombreCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    // Getters y Setters
    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }


    @Override
    public String toString() {
        return nombreCategoria; // Lo que se verá en el JComboBox
    }
}