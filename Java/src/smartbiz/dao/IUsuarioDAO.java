package smartbiz.dao;

import java.util.List;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Usuario;

public interface IUsuarioDAO {
    void insertar(Usuario usuario) throws AccesoDatosException;
    Usuario buscarPorId(int id) throws AccesoDatosException;
    List<Usuario> listar() throws AccesoDatosException;
    void actualizar(Usuario usuario) throws AccesoDatosException;
    void eliminar(int id) throws AccesoDatosException;
}