package org.example.dao;

import org.example.models.ContactoModel;

import java.util.List;

public interface ContactoDao {
    ContactoModel insertar(ContactoModel contacto, List<Integer> idsCategorias);
    void actualizar(ContactoModel contacto);
    void eliminar(int id);
    ContactoModel buscarPorId(int id);
    List<ContactoModel> listarTodos();
}