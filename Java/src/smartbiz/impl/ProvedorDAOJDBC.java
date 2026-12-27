package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IProvedorDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Provedor;

public class ProvedorDAOJDBC implements IProvedorDAO {

    @Override
    public void insertar(Provedor p) throws AccesoDatosException {
        String sql = "INSERT INTO t_proveedor (nombre, nif, email, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getNif());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getTelefono());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar proveedor", e);
        }
    }

    @Override
    public Provedor buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id_proveedor, nombre, nif, email, telefono FROM t_proveedor WHERE id_proveedor = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar proveedor " + id, e);
        }
        return null;
    }

    @Override
    public List<Provedor> listar() throws AccesoDatosException {
        List<Provedor> lista = new ArrayList<>();
        String sql = "SELECT id_proveedor, nombre, nif, email, telefono FROM t_proveedor";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar proveedores", e);
        }
        return lista;
    }

    @Override
    public void actualizar(Provedor p) throws AccesoDatosException {
        String sql = "UPDATE t_proveedor SET nombre = ?, nif = ?, email = ?, telefono = ? WHERE id_proveedor = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getNif());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getTelefono());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar proveedor " + p.getId(), e);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "DELETE FROM t_proveedor WHERE id_proveedor = ?";
		try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar proveedor " + id, e);
        }
    }

    private Provedor mapear(ResultSet rs) throws SQLException {
        Provedor p = new Provedor();
        p.setId(rs.getInt("id_proveedor"));
        p.setNombre(rs.getString("nombre"));
        p.setNif(rs.getString("nif"));
        p.setEmail(rs.getString("email"));
        p.setTelefono(rs.getString("telefono"));
        return p;
    }
}