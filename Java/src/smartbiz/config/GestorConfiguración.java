package smartbiz.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import smartbiz.exception.AccesoDatosException;

public class GestorConfiguración {
	private static final Properties properties = new Properties();
	private static final String RUTA_CONFIG = "config/application.properties";

	static {
		try (InputStream input = new FileInputStream(RUTA_CONFIG)) {
			properties.load(input);
		} catch (IOException e) {
			System.err.println("Error al cargar application.properties: " + e.getMessage());
		}
	}

	public static Connection getConnection() throws AccesoDatosException {
		try {
			String url = properties.getProperty("sgdb.conexion.url") + properties.getProperty("bbdd.nombre");
			String usuario = properties.getProperty("bbdd.usuario");
			String clave = properties.getProperty("bbdd.clave");
			return DriverManager.getConnection(url, usuario, clave);
		} catch (SQLException e) {
			throw new AccesoDatosException("Error al conectar con PostgreSQL", e);
		}
	}
}