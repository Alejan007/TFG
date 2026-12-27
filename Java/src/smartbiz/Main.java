package smartbiz;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import smartbiz.config.GestorConfiguración;
import smartbiz.dao.IAlertaDAO;
import smartbiz.dao.ICategoriaDAO;
import smartbiz.dao.IComparativaDAO;
import smartbiz.dao.IFacturaDAO;
import smartbiz.dao.IInformeDAO;
import smartbiz.dao.IMetodoPagoDAO;
import smartbiz.dao.INegocioDAO;
import smartbiz.dao.IProvedorDAO;
import smartbiz.dao.IUsuarioDAO;
import smartbiz.exception.AccesoDatosException;
import smartbiz.impl.AlertaDAOJDBC;
import smartbiz.impl.CategoriaDAOJDBC;
import smartbiz.impl.ComparativaDAOJDBC;
import smartbiz.impl.FacturaDAOJDBC;
import smartbiz.impl.InformeDAOJDBC;
import smartbiz.impl.MetodoPagoDAOJDBC;
import smartbiz.impl.NegocioDAOJDBC;
import smartbiz.impl.ProvedorDAOJDBC;
import smartbiz.impl.UsuarioDAOJDBC;
import smartbiz.model.Alerta;
import smartbiz.model.Categoria;
import smartbiz.model.Comparativa;
import smartbiz.model.Facturas;
import smartbiz.model.Informe;
import smartbiz.model.LineaFactura;
import smartbiz.model.MetodoPago;
import smartbiz.model.Negocio;
import smartbiz.model.Provedor;
import smartbiz.model.Usuario;

public class Main {

	public static void main(String[] args) {
		System.out.println("=== 1. CONEXION Y METADATOS POSTGRESQL ===");
		try (Connection conn = GestorConfiguración.getConnection()) {
			DatabaseMetaData meta = conn.getMetaData();
			System.out
					.println("Conectado a: " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
			System.out.println("URL: " + meta.getURL());
			System.out.println("Tablas en public:");
			try (ResultSet rs = meta.getTables(null, "public", "%", new String[] { "TABLE" })) {
				while (rs.next()) {
					System.out.println("  - " + rs.getString("TABLE_NAME"));
				}
			}
		} catch (AccesoDatosException e) {
			System.err.println("Error al conectar: " + e.getMessage());
			if (e.getCause() != null) {
				System.err.println("Causa: " + e.getCause().getMessage());
			}
			return;
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}

		IUsuarioDAO usuarioDAO = new UsuarioDAOJDBC();
		INegocioDAO negocioDAO = new NegocioDAOJDBC();
		IProvedorDAO provedorDAO = new ProvedorDAOJDBC();
		ICategoriaDAO categoriaDAO = new CategoriaDAOJDBC();
		IMetodoPagoDAO metodoPagoDAO = new MetodoPagoDAOJDBC();
		IAlertaDAO alertaDAO = new AlertaDAOJDBC();
		IFacturaDAO facturaDAO = new FacturaDAOJDBC();
		IComparativaDAO comparativaDAO = new ComparativaDAOJDBC();
		IInformeDAO informeDAO = new InformeDAOJDBC();

		System.out.println("\n=== 2. ESTADO ACTUAL DE TABLAS (SELECT) ===");
		try {
			List<Usuario> lista = usuarioDAO.listar();
			System.out.println("Total usuarios: " + lista.size());
			for (Usuario u : lista) {
				System.out.println("  [" + u.getId() + "] " + u.getNombre() + " (" + u.getEmail() + ")");
			}
		} catch (AccesoDatosException e) {
			System.out.println("Usuarios -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Negocio> lista = negocioDAO.listar();
			System.out.println("Total negocios: " + lista.size());
			for (Negocio n : lista) {
				System.out.println("  [" + n.getId() + "] " + n.getNombre() + " - " + n.getSector() + " (usuario="
						+ n.getIdUsuario() + ")");
			}
		} catch (AccesoDatosException e) {
			System.out.println("Negocios -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Provedor> lista = provedorDAO.listar();
			System.out.println("Total proveedores: " + lista.size());
			for (Provedor p : lista) {
				System.out.println("  [" + p.getId() + "] " + p.getNombre() + " - NIF: " + p.getNif());
			}
		} catch (AccesoDatosException e) {
			System.out.println("Proveedores -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Categoria> lista = categoriaDAO.listar();
			System.out.println("Total categorias: " + lista.size());
			for (Categoria c : lista) {
				System.out.println("  [" + c.getId() + "] " + c.getNombre() + " (" + c.getTipo() + ")");
			}
		} catch (AccesoDatosException e) {
			System.out.println("Categorias -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<MetodoPago> lista = metodoPagoDAO.listar();
			System.out.println("Total metodos de pago: " + lista.size());
			for (MetodoPago m : lista) {
				System.out.println("  [" + m.getId() + "] " + m.getNombre() + " - " + m.getDescripcion());
			}
		} catch (AccesoDatosException e) {
			System.out.println("Metodos de pago -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Alerta> lista = alertaDAO.listarPorNegocio(1);
			System.out.println("Total alertas (negocio 1): " + lista.size());
			for (Alerta a : lista) {
				System.out.println("  [" + a.getId() + "] leida=" + a.isLeida() + " -> " + a.getMensaje());
			}
		} catch (AccesoDatosException e) {
			System.out.println("Alertas negocio 1 -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Facturas> lista = facturaDAO.listarPorNegocio(1);
			System.out.println("Total facturas (negocio 1): " + lista.size());
			for (Facturas f : lista) {
				System.out.println("  [" + f.getId() + "] " + f.getNumeroFactura() + " importe=" + f.getImporteTotal());
			}
		} catch (AccesoDatosException e) {
			System.out.println("Facturas negocio 1 -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Comparativa> lista = comparativaDAO.listarPorNegocio(1);
			System.out.println("Total comparativas (negocio 1): " + lista.size());
		} catch (AccesoDatosException e) {
			System.out.println("Comparativas negocio 1 -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		try {
			List<Informe> lista = informeDAO.listarPorNegocio(1);
			System.out.println("Total informes (negocio 1): " + lista.size());
		} catch (AccesoDatosException e) {
			System.out.println("Informes negocio 1 -> NO DISPONIBLE (" + e.getMessage() + ")");
		}

		System.out.println("\n=== 3. DEMO EN MEMORIA DE MODELO (SIN INSERTAR) ===");
		LineaFactura l1 = new LineaFactura();
		l1.setDescripcion("Cuota mensual");
		l1.setCantidad(2);
		l1.setPrecioUnitario(45.0f);

		LineaFactura l2 = new LineaFactura();
		l2.setDescripcion("Soporte");
		l2.setCantidad(1);
		l2.setPrecioUnitario(30.0f);

		List<LineaFactura> lineas = new ArrayList<>();
		lineas.add(l1);
		lineas.add(l2);

		Facturas facturaDemo = new Facturas();
		facturaDemo.setNumeroFactura("DEMO-001");
		facturaDemo.setFecha(new Date());
		System.out.println("Total calculado factura demo: " + facturaDemo.calcularTotal(lineas));

		Comparativa compDemo = new Comparativa();
		compDemo.setTotalIngresos(1500f);
		compDemo.setTotalGastos(1000f);
		System.out.println("Variacion comparativa demo (%): " + compDemo.calcularVariacion());
	}
}