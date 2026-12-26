package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartbiz.config.GestorConfiguración;
import smartbiz.dao.ILineaFacturaDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.LineaFactura;

public class LineaFacturaDAOJDBC implements ILineaFacturaDAO {

	@Override
	public void insertar(LineaFactura l) throws AccesoDatosException {
		try (Connection conn = GestorConfiguración.getConnection()) {
			insertar(l, conn);
		} catch (SQLException e) {
			throw new AccesoDatosException("Error de conexión al insertar línea de factura", e);
		}
	}

	@Override
	public void insertar(LineaFactura l, Connection conn) throws AccesoDatosException {
		String sql = "INSERT INTO linea_factura (descripcion, cantidad, precio_unitario, subtotal, id_factura, id_categoria) VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, l.getDescripcion());
			ps.setInt(2, l.getCantidad());
			ps.setFloat(3, l.getPrecioUnitario());
			ps.setFloat(4, l.calcularSubtotal());
			ps.setInt(5, l.getIdFactura());
			ps.setInt(6, l.getIdCategoria());
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al insertar línea de factura", e);
		}
	}

	@Override
	public List<LineaFactura> listarPorFactura(int idFactura) throws AccesoDatosException {
		List<LineaFactura> lista = new ArrayList<>();
		String sql = "SELECT id, descripcion, cantidad, precio_unitario, subtotal, id_factura, id_categoria FROM linea_factura WHERE id_factura = ?";
		try (Connection conn = GestorConfiguración.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, idFactura);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					LineaFactura l = new LineaFactura();
					l.setId(rs.getInt("id"));
					l.setDescripcion(rs.getString("descripcion"));
					l.setCantidad(rs.getInt("cantidad"));
					l.setPrecioUnitario(rs.getFloat("precio_unitario"));
					l.setIdFactura(rs.getInt("id_factura"));
					l.setIdCategoria(rs.getInt("id_categoria"));
					l.calcularSubtotal();
					lista.add(l);
				}
			}
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al listar líneas de la factura " + idFactura, e);
		}
		return lista;
	}

	@Override
	public void eliminarPorFactura(int idFactura, Connection conn) throws AccesoDatosException {
		String sql = "DELETE FROM linea_factura WHERE id_factura = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, idFactura);
			ps.executeUpdate();
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al eliminar líneas de la factura " + idFactura, e);
		}
	}
}