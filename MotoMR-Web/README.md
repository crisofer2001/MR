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

## Como ejecutarlo (para quien revisa)
Requisitos: JDK 17 o superior, Apache Tomcat 10.1 y MySQL.

1. Ejecutar `../database/moto-mr.sql` en MySQL (crea la base `moto_mr` con datos de prueba).
2. Si MySQL usa otro usuario, clave o puerto, configurarlo **sin tocar el codigo**:
   - editando `src/main/resources/db.properties` (y volviendo a generar el war), o
   - con variables de entorno antes de iniciar Tomcat (Windows):
     `set MOTOMR_DB_USUARIO=root` y `set MOTOMR_DB_CLAVE=su_clave`
     (tambien `MOTOMR_DB_HOST`, `MOTOMR_DB_PUERTO` y `MOTOMR_DB_BASE`).
   Por defecto usa `localhost:3306`, base `moto_mr`, usuario `root` y clave vacia.
3. Copiar `dist/motomr-web.war` a la carpeta `webapps` de Tomcat 10.1 e iniciar Tomcat
   (`bin/catalina.bat run` en Windows, `bin/catalina.sh run` en Linux).
4. Abrir `http://localhost:8080/motomr-web/`.

### Generar el war desde el codigo
- Con Maven: `mvn clean package` (queda en `target/motomr-web.war`).
- Sin Maven (Git Bash): `bash construir.sh /ruta/a/apache-tomcat-10.1.XX`.

## Estructura
- `src/main/java/com/motomr/servlet` : ProductoServlet
- `src/main/java/com/motomr/dao` : ProductoDAO (JDBC)
- `src/main/java/com/motomr/modelo` : Producto
- `src/main/java/com/motomr/conexion` : ConexionBD
- `src/main/java/com/motomr/util` : Texto (escape de HTML)
- `src/main/resources/db.properties` : configuracion de la base de datos
- `src/main/webapp` : index.jsp, css/, WEB-INF/vistas, WEB-INF/jspf
- `dist/motomr-web.war` : aplicacion lista para desplegar

## Estandares
Paquetes en minuscula, clases en PascalCase, metodos y variables en camelCase.
Tablas y columnas se usan como estan en el script SQL.
