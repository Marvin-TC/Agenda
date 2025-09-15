package org.example.dao;

import org.example.db.Database;
import org.example.models.UsuarioModel;
import org.example.utils.PasswordUtils;

import java.security.GeneralSecurityException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDaoJdbc implements UsuarioDao {

    @Override
    public String insertar(String nombres, String apellidos, String correo, char[]contrasena) {

        String sql = "INSERT INTO usuarios (nombre, apellido, correo, password_hash, salt) VALUES (?, ?, ?, ?, ?) RETURNING id";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (!existUser(correo)) {
                // Generar salt y hash
                byte[] salt = PasswordUtils.generarSalt();
                byte[] hash = PasswordUtils.hash(contrasena, salt);

                // Asignar parámetros
                ps.setString(1, nombres);
                ps.setString(2, apellidos);
                ps.setString(3, correo);
                ps.setString(4, PasswordUtils.toBase64(hash));
                ps.setString(5, PasswordUtils.toBase64(salt));

                // Ejecutar e insertar
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt("id");
                        return "Usuario insertado con ID: " + idGenerado;
                    }
                }
            } else {
                return "Ya existe el usuario con ese correo";
            }
            return "Error desconocido al insertar usuario";

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el usuario", e);
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("Error al generar hash de la contraseña", e);
        } finally {
            // Limpiar contraseña en memoria por seguridad
        }
    }



    @Override
    public void eliminar(int id) {

    }

    @Override
    public UsuarioModel buscarUsuario(String correo) {
        return null;
    }

    public boolean existUser(String correo) {
        String sql = "SELECT 1 FROM usuarios WHERE correo = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); // true si encuentra coincidencia
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar usuario", e);
        }
    }

    public boolean checkLogin(String correo, char[] password) {
        String sql = "SELECT password_hash, salt FROM usuarios WHERE correo = ? LIMIT 1";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false;

                byte[] hash = PasswordUtils.fromBase64(rs.getString("password_hash"));
                byte[] salt = PasswordUtils.fromBase64(rs.getString("salt"));
                return PasswordUtils.verify(password, salt, hash);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al verificar login", e);
        }
    }
}
