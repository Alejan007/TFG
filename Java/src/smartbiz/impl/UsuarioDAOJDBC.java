package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IUsuarioDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Usuario;

public class UsuarioDAOJDBC implements IUsuarioDAO {

	@Override
	public void insertar(Usuario u) throws AccesoDatosException {
		String sql = "INSERT INTO t_usuario (nombre, email, contrasena, fecha_registro) VALUES (?, ?, ?, ?)";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, u.getNombre());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getContrasena());
			ps.setTimestamp(4, u.getFechaRegistro() != null ? new Timestamp(u.getFechaRegistro().getTime()) : null);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al insertar usuario", e);
		}
	}

	@Override
	public Usuario buscarPorId(int id) throws AccesoDatosException {
		String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_registro FROM t_usuario WHERE id_usuario = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next())
					return mapear(rs);
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al buscar usuario " + id, e);
		}
		return null;
	}

	@Override
	public List<Usuario> listar() throws AccesoDatosException {
		List<Usuario> lista = new ArrayList<>();
		String sql = "SELECT id_usuario, nombre, email, contrasena, fecha_registro FROM t_usuario";
		try (Connection conn = GestorConfiguración.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next())
				lista.add(mapear(rs));
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al listar usuarios", e);
		}
		return lista;
	}

	@Override
	public void actualizar(Usuario u) throws AccesoDatosException {
		String sql = "UPDATE t_usuario SET nombre = ?, email = ?, contrasena = ? WHERE id_usuario = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, u.getNombre());
			ps.setString(2, u.getEmail());
			ps.setString(3, u.getContrasena());
			ps.setInt(4, u.getId());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al actualizar usuario " + u.getId(), e);
		}
	}

	@Override
	public void eliminar(int id) throws AccesoDatosException {
		String sql = "DELETE FROM t_usuario WHERE id_usuario = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al eliminar usuario " + id, e);
		}
	}

	private Usuario mapear(ResultSet rs) throws SQLException {
		Usuario u = new Usuario();
		u.setId(rs.getInt("id_usuario"));
		u.setNombre(rs.getString("nombre"));
		u.setEmail(rs.getString("email"));
		u.setContrasena(rs.getString("contrasena"));
		u.setFechaRegistro(rs.getTimestamp("fecha_registro"));
		return u;
	}
}