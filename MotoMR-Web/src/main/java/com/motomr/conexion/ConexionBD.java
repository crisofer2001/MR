package com.motomr.conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Administra la conexion JDBC con la base de datos de Moto MR.
 * La configuracion se lee de variables de entorno (prioridad) o del archivo
 * db.properties; si no existen se usan los valores por defecto.
 */
public class ConexionBD {

    private static final String ARCHIVO_CONFIGURACION = "/db.properties";
    private static final String URL;
    private static final String USUARIO;
    private static final String CLAVE;

    static {
        Properties propiedades = cargarPropiedades();
        String host = valorDe("MOTOMR_DB_HOST", propiedades, "host", "localhost");
        String puerto = valorDe("MOTOMR_DB_PUERTO", propiedades, "puerto", "3306");
        String base = valorDe("MOTOMR_DB_BASE", propiedades, "base", "moto_mr");
        URL = "jdbc:mysql://" + host + ":" + puerto + "/" + base
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        USUARIO = valorDe("MOTOMR_DB_USUARIO", propiedades, "usuario", "root");
        CLAVE = valorDe("MOTOMR_DB_CLAVE", propiedades, "clave", "");
        try {
            // En un servidor web se carga el driver de forma explicita
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontro el driver de MySQL: " + e.getMessage());
        }
    }

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    private static Properties cargarPropiedades() {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionBD.class.getResourceAsStream(ARCHIVO_CONFIGURACION)) {
            if (entrada != null) {
                propiedades.load(entrada);
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer db.properties: " + e.getMessage());
        }
        return propiedades;
    }

    private static String valorDe(String variable, Properties propiedades, String clave, String porDefecto) {
        String entorno = System.getenv(variable);
        if (entorno != null) {
            return entorno;
        }
        return propiedades.getProperty(clave, porDefecto).trim();
    }
}
