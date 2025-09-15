package org.example.dao;

import org.example.models.UsuarioModel;
public interface UsuarioDao {
    String insertar(String nombres, String apellidos, String correo, char[]contrasena);
    void eliminar(int id);
    UsuarioModel buscarUsuario(String user);
    boolean existUser(String correo);
    boolean checkLogin(String correo, char[] password);
}
