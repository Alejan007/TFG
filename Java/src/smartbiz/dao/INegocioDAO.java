package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Negocio;

public interface INegocioDAO {
	void insertar(Negocio negocio) throws AccesoDatosException;

	Negocio buscarPorId(int id) throws AccesoDatosException;

	List<Negocio> listar() throws AccesoDatosException;

	void actualizar(Negocio negocio) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}