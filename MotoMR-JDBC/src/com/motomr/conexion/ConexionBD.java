package com.motomr.conexion;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Administra la conexion JDBC con la base de datos de Moto MR.
 * La configuracion se lee de variables de entorno (prioridad) o del archivo
 * db.properties ubicado en la carpeta del proyecto; si no existen se usan
 * los valores por defecto.
 */
public class ConexionBD {

    private static final String ARCHIVO_CONFIGURACION = "db.properties";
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

    /**
     * Prueba la conexion. Devuelve null si funciona o el mensaje de error si falla.
     */
    public static String verificarConexion() {
        try (Connection conexion = obtenerConexion()) {
            return conexion.isValid(2) ? null : "La conexion no es valida.";
        } catch (SQLException e) {
            return e.getMessage();
        }
    }

    /**
     * Verifica la conexion y muestra una guia por consola si falla.
     */
    public static boolean probarConexion() {
        String error = verificarConexion();
        if (error == null) {
            return true;
        }
        System.out.println("No se pudo conectar a la base de datos: " + error);
        System.out.println("Revise: MySQL encendido, usuario y clave en db.properties,");
        System.out.println("la base moto_mr creada (database/moto-mr.sql) y el conector .jar en lib/.");
        return false;
    }

    private static Properties cargarPropiedades() {
        Properties propiedades = new Properties();
        File archivo = new File(ARCHIVO_CONFIGURACION);
        if (archivo.isFile()) {
            try (InputStream entrada = new FileInputStream(archivo)) {
                propiedades.load(entrada);
            } catch (IOException e) {
                System.out.println("No se pudo leer db.properties: " + e.getMessage());
            }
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
