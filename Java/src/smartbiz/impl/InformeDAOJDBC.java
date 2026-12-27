package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IInformeDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Informe;

public class InformeDAOJDBC implements IInformeDAO {

	@Override
	public void insertar(Informe i) throws AccesoDatosException {
		String sql = "INSERT INTO t_informe (fecha_generacion, tipo, id_comparativa) VALUES (?, ?, ?)";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setTimestamp(1, i.getFechaGeneracion() != null ? new Timestamp(i.getFechaGeneracion().getTime()) : null);
			ps.setString(2, i.getTipo());
			ps.setInt(3, i.getIdComparativa());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al insertar informe", e);
		}
	}

	@Override
	public Informe buscarPorId(int id) throws AccesoDatosException {
		String sql = "SELECT i.id_informe, i.fecha_generacion, i.tipo, i.id_comparativa, c.id_negocio FROM t_informe i LEFT JOIN t_comparativa c ON i.id_comparativa = c.id_comparativa WHERE i.id_informe = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapear(rs);
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al buscar informe " + id, e);
		}
		return null;
	}

	@Override
	public List<Informe> listarPorNegocio(int idNegocio) throws AccesoDatosException {
		List<Informe> lista = new ArrayList<>();
		String sql = "SELECT i.id_informe, i.fecha_generacion, i.tipo, i.id_comparativa, c.id_negocio FROM t_informe i INNER JOIN t_comparativa c ON i.id_comparativa = c.id_comparativa WHERE c.id_negocio = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, idNegocio);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next())
					lista.add(mapear(rs));
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al listar informes del negocio " + idNegocio, e);
		}
		return lista;
	}

	@Override
	public void eliminar(int id) throws AccesoDatosException {
		String sql = "DELETE FROM t_informe WHERE id_informe = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al eliminar informe " + id, e);
		}
	}

	private Informe mapear(ResultSet rs) throws SQLException {
		Informe i = new Informe();
		i.setId(rs.getInt("id_informe"));
		i.setFechaGeneracion(rs.getTimestamp("fecha_generacion"));
		i.setTipo(rs.getString("tipo"));
		i.setIdComparativa(rs.getInt("id_comparativa"));
		i.setIdNegocio(rs.getInt("id_negocio"));
		return i;
	}
}