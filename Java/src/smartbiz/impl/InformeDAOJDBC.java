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
		String sql = "INSERT INTO informe (fecha_generacion, tipo, id_comparativa, id_negocio) VALUES (?, ?, ?, ?)";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setTimestamp(1, i.getFechaGeneracion() != null ? new Timestamp(i.getFechaGeneracion().getTime()) : null);
			ps.setString(2, i.getTipo());
			ps.setInt(3, i.getIdComparativa());
			ps.setInt(4, i.getIdNegocio());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al insertar informe", e);
		}
	}

	@Override
	public Informe buscarPorId(int id) throws AccesoDatosException {
		String sql = "SELECT id, fecha_generacion, tipo, id_comparativa, id_negocio FROM informe WHERE id = ?";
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
		String sql = "SELECT id, fecha_generacion, tipo, id_comparativa, id_negocio FROM informe WHERE id_negocio = ?";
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
		String sql = "DELETE FROM informe WHERE id = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al eliminar informe " + id, e);
		}
	}

	private Informe mapear(ResultSet rs) throws SQLException {
		Informe i = new Informe();
		i.setId(rs.getInt("id"));
		i.setFechaGeneracion(rs.getTimestamp("fecha_generacion"));
		i.setTipo(rs.getString("tipo"));
		i.setIdComparativa(rs.getInt("id_comparativa"));
		i.setIdNegocio(rs.getInt("id_negocio"));
		return i;
	}
}