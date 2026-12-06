package com.motomr.dao;

import com.motomr.conexion.ConexionBD;
import com.motomr.modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones CRUD (insertar, consultar, actualizar, eliminar) de la tabla PRODUCTO via JDBC.
 */
public class ProductoDAO {

    private static final String COLUMNAS = "ID_Producto, Codigo, Nombre, Categoria, Precio, Stock";

    public boolean insertarProducto(Producto producto) {
        String sql = "INSERT INTO PRODUCTO (Codigo, Nombre, Categoria, Precio, Stock) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getCodigo());
            sentencia.setString(2, producto.getNombre());
            sentencia.setString(3, producto.getCategoria());
            sentencia.setDouble(4, producto.getPrecio());
            sentencia.setInt(5, producto.getStock());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar (el codigo no puede repetirse): " + e.getMessage());
            return false;
        }
    }

    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT " + COLUMNAS + " FROM PRODUCTO ORDER BY Nombre";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                lista.add(convertirFila(resultado));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    public Producto buscarPorId(int idProducto) {
        String sql = "SELECT " + COLUMNAS + " FROM PRODUCTO WHERE ID_Producto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idProducto);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return convertirFila(resultado);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
        return null;
    }

    /**
     * Busca por parte del nombre o del codigo (igual que el buscador del front-end).
     */
    public List<Producto> buscarPorTexto(String texto) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT " + COLUMNAS + " FROM PRODUCTO WHERE Nombre LIKE ? OR Codigo LIKE ? ORDER BY Nombre";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            String patron = "%" + texto + "%";
            sentencia.setString(1, patron);
            sentencia.setString(2, patron);
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    lista.add(convertirFila(resultado));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar por texto: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarProducto(Producto producto) {
        String sql = "UPDATE PRODUCTO SET Codigo = ?, Nombre = ?, Categoria = ?, Precio = ?, Stock = ? WHERE ID_Producto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getCodigo());
            sentencia.setString(2, producto.getNombre());
            sentencia.setString(3, producto.getCategoria());
            sentencia.setDouble(4, producto.getPrecio());
            sentencia.setInt(5, producto.getStock());
            sentencia.setInt(6, producto.getIdProducto());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar (el codigo no puede repetirse): " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarProducto(int idProducto) {
        String sql = "DELETE FROM PRODUCTO WHERE ID_Producto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idProducto);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar (si ya esta en una venta no se puede borrar): " + e.getMessage());
            return false;
        }
    }

    private Producto convertirFila(ResultSet resultado) throws SQLException {
        return new Producto(
                resultado.getInt("ID_Producto"),
                resultado.getString("Codigo"),
                resultado.getString("Nombre"),
                resultado.getString("Categoria"),
                resultado.getDouble("Precio"),
                resultado.getInt("Stock"));
    }
}
