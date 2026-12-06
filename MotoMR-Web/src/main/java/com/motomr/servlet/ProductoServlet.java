package com.motomr.servlet;

import com.motomr.dao.ProductoDAO;
import com.motomr.modelo.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servlet del modulo de productos.
 * GET: listar y buscar, mostrar formulario de producto nuevo o de edicion.
 * POST: guardar (insertar o actualizar) y eliminar.
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private static final String VISTA_LISTA = "/WEB-INF/vistas/productos.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/vistas/formulario.jsp";
    private static final double PRECIO_MAXIMO = 99999999.99;

    private final ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        String accion = textoDe(solicitud.getParameter("accion"));
        switch (accion) {
            case "nuevo":
                mostrarFormulario(solicitud, respuesta, new Producto(), null);
                break;
            case "editar":
                editar(solicitud, respuesta);
                break;
            default:
                listar(solicitud, respuesta);
        }
    }

    @Override
    protected void doPost(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        solicitud.setCharacterEncoding("UTF-8");
        String accion = textoDe(solicitud.getParameter("accion"));
        if ("guardar".equals(accion)) {
            guardar(solicitud, respuesta);
        } else if ("eliminar".equals(accion)) {
            eliminar(solicitud, respuesta);
        } else {
            respuesta.sendRedirect(solicitud.getContextPath() + "/productos");
        }
    }

    private void listar(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        String busqueda = textoDe(solicitud.getParameter("q"));
        List<Producto> productos = busqueda.isEmpty()
                ? productoDAO.listarProductos()
                : productoDAO.buscarPorTexto(busqueda);
        solicitud.setAttribute("productos", productos);
        solicitud.setAttribute("busqueda", busqueda);

        HttpSession sesion = solicitud.getSession();
        Object mensaje = sesion.getAttribute("mensaje");
        if (mensaje != null) {
            solicitud.setAttribute("mensaje", mensaje);
            sesion.removeAttribute("mensaje");
        }
        solicitud.getRequestDispatcher(VISTA_LISTA).forward(solicitud, respuesta);
    }

    private void editar(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        Producto producto = productoDAO.buscarPorId(enteroDe(solicitud.getParameter("id")));
        if (producto == null) {
            guardarMensaje(solicitud, "No existe el producto solicitado.");
            respuesta.sendRedirect(solicitud.getContextPath() + "/productos");
            return;
        }
        mostrarFormulario(solicitud, respuesta, producto, null);
    }

    private void guardar(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        Producto producto = new Producto();
        producto.setIdProducto(Math.max(enteroDe(solicitud.getParameter("id")), 0));
        producto.setCodigo(textoDe(solicitud.getParameter("codigo")));
        producto.setNombre(textoDe(solicitud.getParameter("nombre")));
        producto.setCategoria(textoDe(solicitud.getParameter("categoria")));

        List<String> errores = new ArrayList<>();
        validarTexto(errores, "codigo", producto.getCodigo(), 30);
        validarTexto(errores, "nombre", producto.getNombre(), 150);
        validarTexto(errores, "categoria", producto.getCategoria(), 50);

        double precio = precioDe(solicitud.getParameter("precio"));
        if (!(precio > 0 && precio <= PRECIO_MAXIMO)) {
            errores.add("El precio debe ser un numero mayor a 0.");
        } else {
            producto.setPrecio(precio);
        }

        int stock = enteroDe(solicitud.getParameter("stock"));
        if (stock < 0) {
            errores.add("El stock debe ser un numero entero de 0 en adelante.");
        } else {
            producto.setStock(stock);
        }

        if (!errores.isEmpty()) {
            mostrarFormulario(solicitud, respuesta, producto, errores);
            return;
        }

        boolean esNuevo = producto.getIdProducto() == 0;
        boolean guardado = esNuevo
                ? productoDAO.insertarProducto(producto)
                : productoDAO.actualizarProducto(producto);
        if (!guardado) {
            errores.add("No se pudo guardar. Verifique que el codigo no este repetido "
                    + "y que la base de datos este disponible.");
            mostrarFormulario(solicitud, respuesta, producto, errores);
            return;
        }
        guardarMensaje(solicitud, esNuevo
                ? "Producto guardado correctamente."
                : "Producto actualizado correctamente.");
        respuesta.sendRedirect(solicitud.getContextPath() + "/productos");
    }

    private void eliminar(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws IOException {
        int id = enteroDe(solicitud.getParameter("id"));
        boolean eliminado = id > 0 && productoDAO.eliminarProducto(id);
        guardarMensaje(solicitud, eliminado
                ? "Producto eliminado."
                : "No se pudo eliminar el producto (puede estar registrado en una venta).");
        respuesta.sendRedirect(solicitud.getContextPath() + "/productos");
    }

    private void mostrarFormulario(HttpServletRequest solicitud, HttpServletResponse respuesta,
            Producto producto, List<String> errores) throws ServletException, IOException {
        solicitud.setAttribute("producto", producto);
        solicitud.setAttribute("errores", errores);
        solicitud.getRequestDispatcher(VISTA_FORMULARIO).forward(solicitud, respuesta);
    }

    private void guardarMensaje(HttpServletRequest solicitud, String mensaje) {
        solicitud.getSession().setAttribute("mensaje", mensaje);
    }

    private void validarTexto(List<String> errores, String campo, String valor, int maximo) {
        if (valor.isEmpty() || valor.length() > maximo) {
            errores.add("Ingrese el campo " + campo + " (obligatorio, maximo " + maximo + " caracteres).");
        }
    }

    private String textoDe(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private int enteroDe(String valor) {
        try {
            return Integer.parseInt(textoDe(valor));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private double precioDe(String valor) {
        try {
            return Double.parseDouble(textoDe(valor).replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
