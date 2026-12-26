package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Categoria;

public interface ICategoriaDAO {
	void insertar(Categoria categoria) throws AccesoDatosException;

	Categoria buscarPorId(int id) throws AccesoDatosException;

	List<Categoria> listar() throws AccesoDatosException;

	void actualizar(Categoria categoria) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}