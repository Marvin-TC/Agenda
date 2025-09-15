package org.example.dao;

import org.example.db.Database;
import org.example.models.ContactoModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContactoDaoJdbc implements ContactoDao {

    @Override
    public ContactoModel insertar(ContactoModel contacto, List<Integer> idsCategorias) {
        String sql = "INSERT INTO contactos (nombre, apellido, correo, numero_telefonico) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Insertar contacto
            ps.setString(1, contacto.getNombre());
            ps.setString(2, contacto.getApellido());
            ps.setString(3, contacto.getCorreo());
            ps.setString(4, contacto.getNumeroTelefonico());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int idGenerado = rs.getInt("id");
                    contacto.setId(idGenerado);
                    insertarCategoriasContacto(conn, idGenerado, idsCategorias);
                }
            }
            return contacto;
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar el contacto", e);
        }
    }
    @Override
    public void actualizar(ContactoModel contacto) {

    }

    @Override
    public void eliminar(int id) {

    }

    @Override
    public ContactoModel buscarPorId(int id) {
        return null;
    }

    @Override
    public List<ContactoModel> listarTodos() {
        String sql = "SELECT id, nombre, apellido, correo , numero_telefonico, activo  FROM contactos ORDER BY nombre ASC";
        List<ContactoModel> contactos = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                contactos.add(map(rs));
            }
        }catch (SQLException e) {
            throw new RuntimeException("Error al listar los contactos", e);
        }
        return contactos;
    }

    private ContactoModel map (ResultSet rs) throws SQLException {
        ContactoModel contacto = new ContactoModel();
        contacto.setId(rs.getInt("id"));
        contacto.setNombre(rs.getString("nombre"));
        contacto.setApellido(rs.getString("apellido"));
        contacto.setCorreo(rs.getString("correo"));
        contacto.setNumeroTelefonico(rs.getString("numero_telefonico"));
        contacto.setActivo(rs.getBoolean("activo"));
        return contacto;
    }

    private void insertarCategoriasContacto(Connection conn, int idContacto, List<Integer> idsCategorias) throws SQLException {
        String sql = "INSERT INTO contactos_categoria (id_contacto, id_categoria) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Integer idCat : idsCategorias) {
                ps.setInt(1, idContacto);
                ps.setInt(2, idCat);
                ps.addBatch(); // agrupar inserciones
            }
            ps.executeBatch(); // ejecutar todas juntas
        }
    }
}


