# Moto MR POS - Modulo web de productos (Servlets + JSP)

Modulo web del proyecto Moto MR POS: gestion de productos (repuestos) con
formularios HTML, un Servlet (metodos GET y POST) y paginas JSP, conectado a MySQL por JDBC.

## Que hace
| Pagina | Metodo | Servlet / JSP |
|---|---|---|
| Listar y buscar productos (`/productos?q=texto`) | GET | ProductoServlet -> productos.jsp |
| Formulario de producto nuevo (`?accion=nuevo`) | GET | ProductoServlet -> formulario.jsp |
| Formulario de edicion (`?accion=editar&id=N`) | GET | ProductoServlet -> formulario.jsp |
| Guardar producto (insertar o actualizar) | POST | ProductoServlet (accion=guardar) |
| Eliminar producto | POST | ProductoServlet (accion=eliminar) |

Elementos de JSP usados: directivas `page` e `include`, declaraciones `<%! %>`,
scriptlets `<% %>`, expresiones `<%= %>`, EL (`${...}`) y la accion `<jsp:include>`.
Las vistas estan en `WEB-INF/vistas` para que solo se abran a traves del servlet.

## Estructura
- `src/main/java/com/motomr/servlet` : ProductoServlet
- `src/main/java/com/motomr/dao` : ProductoDAO (JDBC)
- `src/main/java/com/motomr/modelo` : Producto
- `src/main/java/com/motomr/conexion` : ConexionBD
- `src/main/java/com/motomr/util` : Texto (escape de HTML)
- `src/main/webapp` : index.jsp, css/, WEB-INF/vistas, WEB-INF/jspf

## Requisitos
JDK 17 o superior, Apache Tomcat 10.1, Maven 3.9 (o NetBeans/Eclipse con Maven) y MySQL.

## Ejecutar
1. Ejecutar `../database/moto-mr.sql` en MySQL (crea la base `moto_mr` con datos de prueba).
2. Ajustar usuario y clave en `ConexionBD.java` (no subir la clave a GitHub).
3. Generar el war: `mvn clean package` (queda en `target/motomr-web.war`).
4. Copiar el war a la carpeta `webapps` de Tomcat 10.1 e iniciar Tomcat.
5. Abrir `http://localhost:8080/motomr-web/`.

## Estandares
Paquetes en minuscula, clases en PascalCase, metodos y variables en camelCase.
Tablas y columnas se usan como estan en el script SQL.
