package smartbiz.dao;

import java.sql.Connection;
import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Facturas;

public interface IFacturaDAO {
	int insertar(Facturas factura) throws AccesoDatosException;

	int insertar(Facturas factura, Connection conexion) throws AccesoDatosException;

	Facturas buscarPorId(int id) throws AccesoDatosException;

	List<Facturas> listarPorNegocio(int idNegocio) throws AccesoDatosException;

	void actualizar(Facturas factura) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;

	void eliminar(int id, Connection conexion) throws AccesoDatosException;
}