package org.example.dao;

import org.example.models.CategoriaModel;

import java.util.List;

public interface CategoriaDao {
    int  insertar(String nombreCategoria);
    void actualizar (CategoriaModel categoria);
    boolean eliminar(int id);
    List<CategoriaModel> listCategorias();
    boolean existeNombreCategoria(String nombre);
}
