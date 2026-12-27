package smartbiz.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IFacturaDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.model.Facturas;

public class FacturaDAOJDBC implements IFacturaDAO {

    @Override
    public int insertar(Facturas f) throws AccesoDatosException {
        try (Connection conn = GestorConfiguración.getConnection()) {
            return insertar(f, conn);
        } catch (SQLException e) {
            throw new AccesoDatosException("Error de conexión al insertar factura", e);
        }
    }

    @Override
    public int insertar(Facturas f, Connection conn) throws AccesoDatosException {
        String sql = "INSERT INTO t_factura (numero_factura, fecha, importe_total, imagen_original, id_negocio, id_proveedor, id_metodo_pago) VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id_factura";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getNumeroFactura());
            ps.setTimestamp(2, f.getFecha() != null ? new Timestamp(f.getFecha().getTime()) : null);
            ps.setFloat(3, f.getImporteTotal());
            ps.setString(4, f.getImagenOriginal());
            ps.setInt(5, f.getIdNegocio());
            ps.setInt(6, f.getIdProveedor());
            ps.setInt(7, f.getIdMetodoPago());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);
                    f.setId(idGenerado);
                    return idGenerado;
                }
            }
            return -1;
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al insertar factura " + f.getNumeroFactura(), e);
        }
    }

    @Override
    public Facturas buscarPorId(int id) throws AccesoDatosException {
        String sql = "SELECT id_factura, numero_factura, fecha, importe_total, imagen_original, id_negocio, id_proveedor, id_metodo_pago FROM t_factura WHERE id_factura = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al buscar factura " + id, e);
        }
        return null;
    }

    @Override
    public List<Facturas> listarPorNegocio(int idNegocio) throws AccesoDatosException {
        List<Facturas> lista = new ArrayList<>();
        String sql = "SELECT id_factura, numero_factura, fecha, importe_total, imagen_original, id_negocio, id_proveedor, id_metodo_pago FROM t_factura WHERE id_negocio = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idNegocio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al listar facturas del negocio " + idNegocio, e);
        }
        return lista;
    }

    @Override
    public void actualizar(Facturas f) throws AccesoDatosException {
        String sql = "UPDATE t_factura SET numero_factura = ?, fecha = ?, importe_total = ?, imagen_original = ?, id_negocio = ?, id_proveedor = ?, id_metodo_pago = ? WHERE id_factura = ?";
        try (Connection conn = GestorConfiguración.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getNumeroFactura());
            ps.setTimestamp(2, f.getFecha() != null ? new Timestamp(f.getFecha().getTime()) : null);
            ps.setFloat(3, f.getImporteTotal());
            ps.setString(4, f.getImagenOriginal());
            ps.setInt(5, f.getIdNegocio());
            ps.setInt(6, f.getIdProveedor());
            ps.setInt(7, f.getIdMetodoPago());
            ps.setInt(8, f.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al actualizar factura " + f.getId(), e);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        try (Connection conn = GestorConfiguración.getConnection()) {
            eliminar(id, conn);
        } catch (SQLException e) {
            throw new AccesoDatosException("Error de conexión al eliminar factura", e);
        }
    }

    @Override
    public void eliminar(int id, Connection conn) throws AccesoDatosException {
        String sql = "DELETE FROM t_factura WHERE id_factura = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AccesoDatosException("Error al eliminar factura " + id, e);
        }
    }

    private Facturas mapear(ResultSet rs) throws SQLException {
        Facturas f = new Facturas();
        f.setId(rs.getInt("id_factura"));
        f.setNumeroFactura(rs.getString("numero_factura"));
        f.setFecha(rs.getTimestamp("fecha"));
        f.setImporteTotal(rs.getFloat("importe_total"));
        f.setImagenOriginal(rs.getString("imagen_original"));
        f.setIdNegocio(rs.getInt("id_negocio"));
        f.setIdProveedor(rs.getInt("id_proveedor"));
        f.setIdMetodoPago(rs.getInt("id_metodo_pago"));
        return f;
    }
}