package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Provedor;

public interface IProvedorDAO {
    void insertar(Provedor provedor) throws AccesoDatosException;
    Provedor buscarPorId(int id) throws AccesoDatosException;
    List<Provedor> listar() throws AccesoDatosException;
    void actualizar(Provedor provedor) throws AccesoDatosException;
    void eliminar(int id) throws AccesoDatosException;
}
