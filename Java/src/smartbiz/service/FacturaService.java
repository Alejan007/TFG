package smartbiz.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IFacturaDAO;
import smartbiz.dao.ILineaFacturaDAO;
import smartbiz.impl.FacturaDAOJDBC;
import smartbiz.impl.LineaFacturaDAOJDBC;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Facturas;
import smartbiz.model.LineaFactura;

public class FacturaService {

	private final IFacturaDAO facturaDAO = new FacturaDAOJDBC();
	private final ILineaFacturaDAO lineaDAO = new LineaFacturaDAOJDBC();

	public void guardarFacturaCompleta(Facturas factura, List<LineaFactura> lineas) throws AccesoDatosException {
		Connection conn = null;
		try {
			conn = GestorConfiguración.getConnection();
			conn.setAutoCommit(false);

			factura.calcularTotal(lineas);
			int idFactura = facturaDAO.insertar(factura, conn);

			for (LineaFactura linea : lineas) {
				linea.setIdFactura(idFactura);
				lineaDAO.insertar(linea, conn);
			}

			conn.commit();
		} catch (Exception e) {
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					throw new AccesoDatosException("Error al hacer rollback de la factura", ex);
				}
			}
			if (e instanceof AccesoDatosException) {
				throw (AccesoDatosException) e;
			}
			throw new AccesoDatosException("Error al guardar la factura completa", e);
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					System.err.println("Error al cerrar conexión: " + e.getMessage());
				}
			}
		}
	}

	public void eliminarFacturaCompleta(int idFactura) throws AccesoDatosException {
		Connection conn = null;
		try {
			conn = GestorConfiguración.getConnection();
			conn.setAutoCommit(false);

			lineaDAO.eliminarPorFactura(idFactura, conn);
			facturaDAO.eliminar(idFactura, conn);

			conn.commit();
		} catch (Exception e) {
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					throw new AccesoDatosException("Error al hacer rollback al eliminar factura", ex);
				}
			}
			if (e instanceof AccesoDatosException) {
				throw (AccesoDatosException) e;
			}
			throw new AccesoDatosException("Error al eliminar la factura " + idFactura, e);
		} finally {
			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					System.err.println("Error al cerrar conexión: " + e.getMessage());
				}
			}
		}
	}
}