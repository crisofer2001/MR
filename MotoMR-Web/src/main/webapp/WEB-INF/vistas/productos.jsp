<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.motomr.modelo.Producto, com.motomr.util.Texto" %>
<%!
    private String formatoPrecio(double precio) {
        return String.format("$%,.0f", precio);
    }
%>
<%
    List<Producto> productos = (List<Producto>) request.getAttribute("productos");
    String busqueda = (String) request.getAttribute("busqueda");
    String mensaje = (String) request.getAttribute("mensaje");
    request.setAttribute("titulo", "Productos");
%>
<%@ include file="/WEB-INF/jspf/encabezado.jspf" %>
<h1>Productos</h1>

<% if (mensaje != null) { %>
<p class="aviso" role="status"><%= Texto.escapar(mensaje) %></p>
<% } %>

<form class="barra" action="productos" method="get">
    <label class="grow">Buscar producto
        <input type="search" name="q" value="<%= Texto.escapar(busqueda) %>" placeholder="Nombre o c&oacute;digo">
    </label>
    <button class="btn" type="submit">Buscar</button>
    <a class="btn ghost" href="productos">Ver todos</a>
    <a class="btn ok" href="productos?accion=nuevo">Agregar producto</a>
</form>

<div class="tablewrap">
<table>
    <thead>
        <tr><th>C&oacute;digo</th><th>Producto</th><th>Categor&iacute;a</th><th class="num">Precio</th><th class="num">Stock</th><th>Acciones</th></tr>
    </thead>
    <tbody>
    <% for (Producto producto : productos) { %>
        <tr>
            <td><%= Texto.escapar(producto.getCodigo()) %></td>
            <td><%= Texto.escapar(producto.getNombre()) %></td>
            <td><%= Texto.escapar(producto.getCategoria()) %></td>
            <td class="num"><%= formatoPrecio(producto.getPrecio()) %></td>
            <td class="num">
                <% if (producto.getStock() <= 5) { %>
                    <span class="tag bajo"><%= producto.getStock() %></span>
                <% } else { %>
                    <span class="tag ok"><%= producto.getStock() %></span>
                <% } %>
            </td>
            <td class="acciones">
                <a class="btn sm ghost" href="productos?accion=editar&amp;id=<%= producto.getIdProducto() %>">Editar</a>
                <form class="en-linea" action="productos" method="post"
                      onsubmit="return confirm('&iquest;Eliminar este producto?');">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="id" value="<%= producto.getIdProducto() %>">
                    <button class="btn sm peligro" type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
    <% } %>
    <% if (productos.isEmpty()) { %>
        <tr><td colspan="6" class="vacio">Sin resultados.</td></tr>
    <% } %>
    </tbody>
</table>
</div>
<jsp:include page="/WEB-INF/jspf/pie.jsp" />
