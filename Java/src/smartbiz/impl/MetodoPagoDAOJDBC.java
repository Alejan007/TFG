package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IMetodoPagoDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.MetodoPago;

public class MetodoPagoDAOJDBC implements IMetodoPagoDAO {

    @Override
    public void insertar(MetodoPago m) throws AccesoDatosException {
        String sql = "INSERT INTO t_metodo_pago (nombre, descripcion) VALUES (?, ?)";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getDescripcion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar método de pago", e);
        }
    }

    @Override
    public MetodoPago buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id_metodo, nombre, descripcion FROM t_metodo_pago WHERE id_metodo = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar método de pago " + id, e);
        }
        return null;
    }

    @Override
    public List<MetodoPago> listar() throws AccesoDatosException {
        List<MetodoPago> lista = new ArrayList<>();
        String sql = "SELECT id_metodo, nombre, descripcion FROM t_metodo_pago";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar métodos de pago", e);
        }
        return lista;
    }

    @Override
    public void actualizar(MetodoPago m) throws AccesoDatosException {
        String sql = "UPDATE t_metodo_pago SET nombre = ?, descripcion = ? WHERE id_metodo = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setString(2, m.getDescripcion());
            ps.setInt(3, m.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar método de pago " + m.getId(), e);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "DELETE FROM t_metodo_pago WHERE id_metodo = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar método de pago " + id, e);
        }
    }

    private MetodoPago mapear(ResultSet rs) throws SQLException {
        MetodoPago m = new MetodoPago();
        m.setId(rs.getInt("id_metodo"));
        m.setNombre(rs.getString("nombre"));
        m.setDescripcion(rs.getString("descripcion"));
        return m;
    }
}