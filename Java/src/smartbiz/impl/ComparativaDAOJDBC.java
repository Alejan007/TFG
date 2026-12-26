package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IComparativaDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Comparativa;

public class ComparativaDAOJDBC implements IComparativaDAO {

    @Override
    public void insertar(Comparativa c) throws AccesoDatosException {
        String sql = "INSERT INTO comparativa (periodo_inicio, periodo_fin, total_gastos, total_ingresos, variacion_porcentaje, id_negocio) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, c.getPeriodoInicio() != null ? new Timestamp(c.getPeriodoInicio().getTime()) : null);
            ps.setTimestamp(2, c.getPeriodoFin() != null ? new Timestamp(c.getPeriodoFin().getTime()) : null);
            ps.setFloat(3, c.getTotalGastos());
            ps.setFloat(4, c.getTotalIngresos());
            ps.setFloat(5, c.getVariacionPorcentaje());
            ps.setInt(6, c.getIdNegocio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar comparativa", e);
        }
    }

    @Override
    public Comparativa buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id, periodo_inicio, periodo_fin, total_gastos, total_ingresos, variacion_porcentaje, id_negocio FROM comparativa WHERE id = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar comparativa " + id, e);
        }
        return null;
    }

    @Override
    public List<Comparativa> listarPorNegocio(int idNegocio) throws AccesoDatosException {
        List<Comparativa> lista = new ArrayList<>();
        String sql = "SELECT id, periodo_inicio, periodo_fin, total_gastos, total_ingresos, variacion_porcentaje, id_negocio FROM comparativa WHERE id_negocio = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idNegocio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar comparativas del negocio " + idNegocio, e);
        }
        return lista;
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "DELETE FROM comparativa WHERE id = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar comparativa " + id, e);
        }
    }

    private Comparativa mapear(ResultSet rs) throws SQLException {
        Comparativa c = new Comparativa();
        c.setId(rs.getInt("id"));
        c.setPeriodoInicio(rs.getTimestamp("periodo_inicio"));
        c.setPeriodoFin(rs.getTimestamp("periodo_fin"));
        c.setTotalGastos(rs.getFloat("total_gastos"));
        c.setTotalIngresos(rs.getFloat("total_ingresos"));
        c.setVariacionPorcentaje(rs.getFloat("variacion_porcentaje"));
        c.setIdNegocio(rs.getInt("id_negocio"));
        return c;
    }
}