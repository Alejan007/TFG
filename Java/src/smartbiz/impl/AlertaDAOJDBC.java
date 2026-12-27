package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IAlertaDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Alerta;

public class AlertaDAOJDBC implements IAlertaDAO {

	@Override
	public void insertar(Alerta alerta) throws AccesoDatosException {
		String sql = "INSERT INTO t_alerta (mensaje, fecha_generada, leida, id_negocio) VALUES (?, ?, ?, ?)";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, alerta.getMensaje());
			ps.setTimestamp(2,
					alerta.getFechaGenerada() != null ? new Timestamp(alerta.getFechaGenerada().getTime()) : null);
			ps.setBoolean(3, alerta.isLeida());
			ps.setInt(4, alerta.getIdNegocio());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al insertar la alerta", e);
		}
	}

	@Override
	public Alerta buscarPorId(int id) throws AccesoDatosException {
		String sql = "SELECT id_alerta, mensaje, fecha_generada, leida, id_negocio FROM t_alerta WHERE id_alerta = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapear(rs);
				}
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al buscar la alerta con id " + id, e);
		}
		return null;
	}

	@Override
	public List<Alerta> listarPorNegocio(int idNegocio) throws AccesoDatosException {
		List<Alerta> lista = new ArrayList<>();
		String sql = "SELECT id_alerta, mensaje, fecha_generada, leida, id_negocio FROM t_alerta WHERE id_negocio = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, idNegocio);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					lista.add(mapear(rs));
				}
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al listar las alertas del negocio " + idNegocio, e);
		}
		return lista;
	}

	@Override
	public void marcarLeida(int id) throws AccesoDatosException {
		String sql = "UPDATE t_alerta SET leida = TRUE WHERE id_alerta = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al marcar como leída la alerta " + id, e);
		}
	}

	@Override
	public void eliminar(int id) throws AccesoDatosException {
		String sql = "DELETE FROM t_alerta WHERE id_alerta = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al eliminar la alerta " + id, e);
		}
	}

	private Alerta mapear(ResultSet rs) throws SQLException {
		Alerta alerta = new Alerta();
		alerta.setId(rs.getInt("id_alerta"));
		alerta.setMensaje(rs.getString("mensaje"));
		alerta.setFechaGenerada(rs.getTimestamp("fecha_generada"));
		alerta.setLeida(rs.getBoolean("leida"));
		alerta.setIdNegocio(rs.getInt("id_negocio"));
		return alerta;
	}
}