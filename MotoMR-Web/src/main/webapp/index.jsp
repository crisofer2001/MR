<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
    private static final String NOMBRE_SISTEMA = "Moto MR POS";
%>
<% request.setAttribute("titulo", "Inicio"); %>
<%@ include file="/WEB-INF/jspf/encabezado.jspf" %>
<h1>Bienvenido a <%= NOMBRE_SISTEMA %></h1>
<p class="nota">Punto de venta de repuestos para moto: inventario y facturaci&oacute;n.</p>
<p><a class="btn ok" href="productos">Gestionar productos</a></p>
<jsp:include page="/WEB-INF/jspf/pie.jsp" />
