package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.INegocioDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Negocio;

public class NegocioDAOJDBC implements INegocioDAO {

    @Override
    public void insertar(Negocio n) throws AccesoDatosException {
        String sql = "INSERT INTO t_negocio (nombre_negocio, sector, id_usuario) VALUES (?, ?, ?)";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getNombre());
            ps.setString(2, n.getSector());
            ps.setInt(3, n.getIdUsuario());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar negocio", e);
        }
    }

    @Override
    public Negocio buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id_negocio, nombre_negocio, sector, id_usuario FROM t_negocio WHERE id_negocio = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar negocio " + id, e);
        }
        return null;
    }

    @Override
    public List<Negocio> listar() throws AccesoDatosException {
        List<Negocio> lista = new ArrayList<>();
        String sql = "SELECT id_negocio, nombre_negocio, sector, id_usuario FROM t_negocio";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar negocios", e);
        }
        return lista;
    }

    @Override
    public void actualizar(Negocio n) throws AccesoDatosException {
        String sql = "UPDATE t_negocio SET nombre_negocio = ?, sector = ?, id_usuario = ? WHERE id_negocio = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getNombre());
            ps.setString(2, n.getSector());
            ps.setInt(3, n.getIdUsuario());
            ps.setInt(4, n.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar negocio " + n.getId(), e);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "DELETE FROM t_negocio WHERE id_negocio = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar negocio " + id, e);
        }
    }

    private Negocio mapear(ResultSet rs) throws SQLException {
        Negocio n = new Negocio();
        n.setId(rs.getInt("id_negocio"));
        n.setNombre(rs.getString("nombre_negocio"));
        n.setSector(rs.getString("sector"));
        n.setIdUsuario(rs.getInt("id_usuario"));
        return n;
    }
}