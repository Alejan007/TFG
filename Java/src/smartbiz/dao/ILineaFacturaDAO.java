package smartbiz.dao;

import java.sql.Connection;
import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.LineaFactura;

public interface ILineaFacturaDAO {
	void insertar(LineaFactura linea) throws AccesoDatosException;

	void insertar(LineaFactura linea, Connection conexion) throws AccesoDatosException;

	List<LineaFactura> listarPorFactura(int idFactura) throws AccesoDatosException;

	void eliminarPorFactura(int idFactura, Connection conexion) throws AccesoDatosException;
}