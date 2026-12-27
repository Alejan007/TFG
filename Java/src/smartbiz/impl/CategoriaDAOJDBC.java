package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import smartbiz.config.GestorConfiguración;
import smartbiz.dao.ICategoriaDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Categoria;

public class CategoriaDAOJDBC implements ICategoriaDAO {

    @Override
    public void insertar(Categoria c) throws AccesoDatosException {
        String sql = "INSERT INTO t_categoria (nombre, tipo) VALUES (?, ?)";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getTipo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar categoría", e);
        }
    }

    @Override
    public Categoria buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id_categoria, nombre, tipo FROM t_categoria WHERE id_categoria = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar categoría " + id, e);
        }
        return null;
    }

    @Override
    public List<Categoria> listar() throws AccesoDatosException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre, tipo FROM t_categoria";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar categorías", e);
        }
        return lista;
    }

    @Override
    public void actualizar(Categoria c) throws AccesoDatosException {
        String sql = "UPDATE t_categoria SET nombre = ?, tipo = ? WHERE id_categoria = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getTipo());
            ps.setInt(3, c.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar categoría " + c.getId(), e);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "DELETE FROM t_categoria WHERE id_categoria = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar categoría " + id, e);
        }
    }

    private Categoria mapear(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setId(rs.getInt("id_categoria"));
        c.setNombre(rs.getString("nombre"));
        c.setTipo(rs.getString("tipo"));
        return c;
    }
}