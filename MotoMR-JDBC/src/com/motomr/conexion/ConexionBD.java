package com.motomr.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexion JDBC con la base de datos de Moto MR.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/moto_mr"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionBD() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /**
     * Verifica la conexion y muestra una guia si falla.
     */
    public static boolean probarConexion() {
        try (Connection conexion = obtenerConexion()) {
            return conexion.isValid(2);
        } catch (SQLException e) {
            System.out.println("No se pudo conectar a la base de datos: " + e.getMessage());
            System.out.println("Revise: MySQL encendido, usuario y clave en ConexionBD.java,");
            System.out.println("la base moto_mr creada (database/moto_mr_1.sql) y el conector .jar agregado.");
            return false;
        }
    }
}
