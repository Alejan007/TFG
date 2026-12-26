package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Alerta;

public interface IAlertaDAO {
    void insertar(Alerta alerta) throws AccesoDatosException;
    Alerta buscarPorId(int id) throws AccesoDatosException;

	List<Alerta> listarPorNegocio(int idNegocio) throws AccesoDatosException;

	void marcarLeida(int id) throws AccesoDatosException;

	void eliminar(int id) throws AccesoDatosException;
}