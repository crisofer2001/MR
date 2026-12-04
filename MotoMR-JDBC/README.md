# Moto MR - Modulo de inventario (Java + JDBC + MySQL)

CRUD de la tabla `PRODUCTO` de la base `moto_mr` con JDBC.

## Estructura
- `src/com/motomr/conexion`  : conexion a la BD (ConexionBD)
- `src/com/motomr/modelo`    : clases de entidad (Producto)
- `src/com/motomr/dao`       : acceso a datos (ProductoDAO)
- `src/com/motomr/principal` : menu de consola (Main)
- `database/moto-mr.sql`   : script unificado (tablas + datos de prueba)
- `lib/` : coloque aqui `mysql-connector-j-X.X.X.jar`

## Ejecutar
1. Ejecutar `database/moto-mr.sql` en MySQL/MariaDB (recrea las tablas).
2. Ajustar usuario y clave en `ConexionBD.java`.
3. Agregar el .jar del conector al classpath (NetBeans/Eclipse: Libraries > Add JAR).
4. Ejecutar `com.motomr.principal.Main`.

## Funciones
Insertar, listar, buscar por id, buscar por nombre o codigo, actualizar y eliminar productos,
con validacion de datos (campos obligatorios, precio > 0, stock >= 0) y confirmacion al eliminar.

## Estandares
Paquetes en minuscula; clases en PascalCase; metodos y variables en camelCase.
Tablas y columnas se usan tal cual estan en el script SQL (PRODUCTO, ID_Producto, Codigo, ...).
## Referencias del proyecto
- Prototipo: frontend/productos.html
- Base de datos: database/moto-mr.sql
- Tabla trabajada: PRODUCTO (ID_Producto, Codigo, Nombre, Categoria, Precio, Stock)
