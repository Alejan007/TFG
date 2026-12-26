package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Comparativa;

public interface IComparativaDAO {
	void insertar(Comparativa comparativa) throws AccesoDatosException;

	Comparativa buscarPorId(int id) throws AccesoDatosException;

	List<Comparativa> listarPorNegocio(int idNegocio) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}