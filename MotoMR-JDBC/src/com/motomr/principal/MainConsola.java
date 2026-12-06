package com.motomr.principal;

import com.motomr.conexion.ConexionBD;
import com.motomr.dao.ProductoDAO;
import com.motomr.modelo.Producto;
import java.util.List;
import java.util.Scanner;

/**
 * Version de consola del modulo de inventario de Moto MR (alternativa a la interfaz grafica).
 */
public class MainConsola {

    public static void main(String[] args) {
        if (!ConexionBD.probarConexion()) {
            return;
        }
        ProductoDAO productoDAO = new ProductoDAO();
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MOTO MR - Inventario de repuestos ===");
            System.out.println("1. Insertar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar por id");
            System.out.println("4. Buscar por nombre o codigo");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = leerEntero(teclado);

            switch (opcion) {
                case 1:
                    Producto nuevo = pedirDatos(teclado, 0);
                    System.out.println(productoDAO.insertarProducto(nuevo) ? "Producto guardado." : "No se pudo guardar.");
                    break;
                case 2:
                    imprimirLista(productoDAO.listarProductos());
                    break;
                case 3:
                    System.out.print("Id: ");
                    Producto encontrado = productoDAO.buscarPorId(leerEntero(teclado));
                    System.out.println(encontrado != null ? encontrado : "No existe ese id.");
                    break;
                case 4:
                    System.out.print("Nombre o codigo (o parte): ");
                    imprimirLista(productoDAO.buscarPorTexto(teclado.nextLine().trim()));
                    break;
                case 5:
                    System.out.print("Id del producto a actualizar: ");
                    int idActualizar = leerEntero(teclado);
                    Producto actual = productoDAO.buscarPorId(idActualizar);
                    if (actual == null) {
                        System.out.println("No existe ese id.");
                    } else {
                        System.out.println("Actual: " + actual);
                        Producto cambios = pedirDatos(teclado, idActualizar);
                        System.out.println(productoDAO.actualizarProducto(cambios) ? "Actualizado." : "No se pudo actualizar.");
                    }
                    break;
                case 6:
                    System.out.print("Id del producto a eliminar: ");
                    int idEliminar = leerEntero(teclado);
                    Producto aEliminar = productoDAO.buscarPorId(idEliminar);
                    if (aEliminar == null) {
                        System.out.println("No existe ese id.");
                    } else {
                        System.out.print("Eliminar " + aEliminar.getNombre() + "? (s/n): ");
                        if (teclado.nextLine().trim().equalsIgnoreCase("s")) {
                            System.out.println(productoDAO.eliminarProducto(idEliminar) ? "Eliminado." : "No se elimino.");
                        } else {
                            System.out.println("Cancelado.");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
        teclado.close();
    }

    private static void imprimirLista(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("Sin resultados.");
        }
        for (Producto producto : productos) {
            System.out.println(producto);
        }
    }

    private static Producto pedirDatos(Scanner teclado, int idProducto) {
        Producto producto = new Producto();
        producto.setIdProducto(idProducto);
        producto.setCodigo(leerTexto(teclado, "Codigo", 30));
        producto.setNombre(leerTexto(teclado, "Nombre", 150));
        producto.setCategoria(leerTexto(teclado, "Categoria", 50));
        producto.setPrecio(leerPrecio(teclado));
        producto.setStock(leerStock(teclado));
        return producto;
    }

    private static String leerTexto(Scanner teclado, String campo, int maximo) {
        while (true) {
            System.out.print(campo + ": ");
            String texto = teclado.nextLine().trim();
            if (!texto.isEmpty() && texto.length() <= maximo) {
                return texto;
            }
            System.out.println("Dato obligatorio (maximo " + maximo + " caracteres).");
        }
    }

    private static double leerPrecio(Scanner teclado) {
        while (true) {
            System.out.print("Precio: ");
            try {
                double precio = Double.parseDouble(teclado.nextLine().trim().replace(',', '.'));
                if (precio > 0) {
                    return precio;
                }
            } catch (NumberFormatException e) {
                // se vuelve a pedir el dato
            }
            System.out.println("Ingrese un precio mayor a 0.");
        }
    }

    private static int leerStock(Scanner teclado) {
        while (true) {
            System.out.print("Stock: ");
            int stock = leerEntero(teclado);
            if (stock >= 0) {
                return stock;
            }
            System.out.println("Ingrese un numero entero de 0 en adelante.");
        }
    }

    private static int leerEntero(Scanner teclado) {
        try {
            return Integer.parseInt(teclado.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
