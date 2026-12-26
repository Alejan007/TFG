package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Informe;

public interface IInformeDAO {
	void insertar(Informe informe) throws AccesoDatosException;

	Informe buscarPorId(int id) throws AccesoDatosException;

	List<Informe> listarPorNegocio(int idNegocio) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}