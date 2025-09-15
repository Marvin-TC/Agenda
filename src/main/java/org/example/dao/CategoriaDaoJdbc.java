package org.example.dao;

import org.example.db.Database;
import org.example.models.CategoriaModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDaoJdbc implements CategoriaDao{
    @Override
    public int insertar(String nombreCategoria) {
        // Validar si ya existe
        if (existeNombreCategoria(nombreCategoria)) {
            return -1;
        }
        String sql = "INSERT INTO categorias (nombre_categoria) VALUES (?) RETURNING id_categoria";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombreCategoria);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_categoria");
                }
            }
            return 0; // no se insertó nada
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar la categoría", e);
        }
    }

    @Override
    public void actualizar(CategoriaModel categoria) {
        final int id = categoria.getIdCategoria();
        final String nuevoNombre = categoria.getNombreCategoria().trim();
        if (nuevoNombre.isEmpty()) {
            throw new RuntimeException("El nombre de la categoría no puede estar vacío");
        }
        if (existeNombreCategoria(nuevoNombre)) {
            throw new RuntimeException("Ya existe una categoría con ese nombre");
        }
        final String sql = "UPDATE categorias SET nombre_categoria = ? WHERE id_categoria = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new RuntimeException("No se encontró la categoría con id " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la categoría", e);
        }
    }

    @Override
    public boolean eliminar(int id) {
        String checkSql = "SELECT 1 FROM contactos_categoria WHERE id_categoria = ? LIMIT 1";
        String deleteSql = "DELETE FROM categorias WHERE id_categoria = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {

            // Validar si existe relación
            checkPs.setInt(1, id);
            try (ResultSet rs = checkPs.executeQuery()) {
                if (rs.next()) {
                    // Hay al menos un registro asignado → no eliminar
                    return false;
                }
            }
            // Si no está en uso, eliminar
            try (PreparedStatement delPs = conn.prepareStatement(deleteSql)) {
                delPs.setInt(1, id);
                int filas = delPs.executeUpdate();
                return filas > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar categoría", e);
        }
    }

    @Override
    public List<CategoriaModel> listCategorias() {
        String sql = "SELECT id_categoria, nombre_categoria FROM categorias ORDER BY nombre_categoria";
        List<CategoriaModel> categorias = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                CategoriaModel categoria = new CategoriaModel();
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setNombreCategoria(rs.getString("nombre_categoria"));
                categorias.add(categoria);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar categorías", e);
        }
        return categorias;
    }

    @Override
    public boolean existeNombreCategoria(String nombre) {
        String sql = "SELECT 1 FROM categorias WHERE LOWER(nombre_categoria) = LOWER(?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al verificar la categoría", e);
        }
    }
}
