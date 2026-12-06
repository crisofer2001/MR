<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.motomr.modelo.Producto, com.motomr.util.Texto" %>
<%
    Producto producto = (Producto) request.getAttribute("producto");
    List<String> errores = (List<String>) request.getAttribute("errores");
    boolean esNuevo = producto.getIdProducto() == 0;
    String precio = producto.getPrecio() > 0 ? String.valueOf(producto.getPrecio()) : "";
    request.setAttribute("titulo", esNuevo ? "Agregar producto" : "Editar producto");
%>
<%@ include file="/WEB-INF/jspf/encabezado.jspf" %>
<h1><%= esNuevo ? "Agregar producto" : "Editar producto" %></h1>

<% if (errores != null && !errores.isEmpty()) { %>
<div class="errores" role="alert">
    <strong>Revise los datos:</strong>
    <ul>
    <% for (String error : errores) { %>
        <li><%= Texto.escapar(error) %></li>
    <% } %>
    </ul>
</div>
<% } %>

<form class="formulario" action="productos" method="post">
    <input type="hidden" name="accion" value="guardar">
    <input type="hidden" name="id" value="<%= producto.getIdProducto() %>">

    <label>C&oacute;digo
        <input type="text" name="codigo" maxlength="30" required value="<%= Texto.escapar(producto.getCodigo()) %>">
    </label>
    <label>Nombre
        <input type="text" name="nombre" maxlength="150" required value="<%= Texto.escapar(producto.getNombre()) %>">
    </label>
    <label>Categor&iacute;a
        <input type="text" name="categoria" maxlength="50" required list="categorias" value="<%= Texto.escapar(producto.getCategoria()) %>">
        <datalist id="categorias">
            <option value="Transmision"><option value="Frenos"><option value="Motor">
            <option value="Lubricantes"><option value="Electrico"><option value="Accesorios">
        </datalist>
    </label>
    <label>Precio
        <input type="number" name="precio" min="0.01" step="0.01" required value="<%= precio %>">
    </label>
    <label>Stock
        <input type="number" name="stock" min="0" step="1" required value="<%= producto.getStock() %>">
    </label>

    <div class="fila">
        <button class="btn ok" type="submit">Guardar</button>
        <a class="btn ghost" href="productos">Cancelar</a>
    </div>
</form>
<jsp:include page="/WEB-INF/jspf/pie.jsp" />
