package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.MetodoPago;

public interface IMetodoPagoDAO {
	void insertar(MetodoPago metodo) throws AccesoDatosException;

	MetodoPago buscarPorId(int id) throws AccesoDatosException;

	List<MetodoPago> listar() throws AccesoDatosException;

	void actualizar(MetodoPago metodo) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}