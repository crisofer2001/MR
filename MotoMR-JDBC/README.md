# Moto MR - Modulo de inventario (Java + JDBC + MySQL)

Aplicacion de escritorio (Java Swing) con CRUD de la tabla `PRODUCTO` de la base `moto_mr`,
conectada por JDBC. Tambien incluye una version de consola (`MainConsola`).

## Funciones (CRUD)
| Operacion | Como se hace en la interfaz |
|---|---|
| Insertar | Llenar el formulario y pulsar **Insertar** |
| Consultar | La tabla lista todos los productos; el buscador filtra por nombre o codigo |
| Actualizar | Seleccionar una fila, cambiar los datos y pulsar **Actualizar** |
| Eliminar | Seleccionar una fila y pulsar **Eliminar** (pide confirmacion) |

Validaciones: campos obligatorios, precio mayor a 0, stock entero de 0 en adelante y codigo no repetido.

## Como ejecutarlo
Requisitos: JDK 11 o superior y MySQL. El conector `mysql-connector-j` debe estar en la carpeta `lib/`.

1. Ejecutar `database/moto-mr.sql` en MySQL (recrea las tablas y carga datos de prueba).
2. Si MySQL usa otro usuario, clave o puerto, editar `db.properties`
   (o definir las variables de entorno `MOTOMR_DB_USUARIO`, `MOTOMR_DB_CLAVE`, `MOTOMR_DB_HOST`, `MOTOMR_DB_PUERTO`).
   Por defecto usa `localhost:3306`, usuario `root` y clave vacia.
3. Abrir la interfaz:
   - Windows: doble clic en `ejecutar.bat`.
   - Git Bash, Linux o macOS: `bash ejecutar.sh`.
   - NetBeans o Eclipse: agregar el `.jar` de `lib/` como libreria y ejecutar la clase `com.motomr.principal.Main`.

## Estructura (paquetes)
- `com.motomr.conexion` : ConexionBD (conexion JDBC y configuracion)
- `com.motomr.modelo` : Producto (entidad)
- `com.motomr.dao` : ProductoDAO (insertar, consultar, actualizar, eliminar)
- `com.motomr.vista` : VentanaProductos y PanelProductos (interfaz Swing)
- `com.motomr.principal` : Main (interfaz grafica) y MainConsola (menu de consola)

## Estandares de codificacion
| Elemento | Convencion | Ejemplos |
|---|---|---|
| Paquetes | minuscula, sin guiones | `com.motomr.dao`, `com.motomr.vista` |
| Clases | PascalCase, sustantivos | `ProductoDAO`, `PanelProductos`, `ConexionBD` |
| Metodos | camelCase, empiezan con verbo | `insertarProducto`, `buscarPorTexto`, `mostrarEnTabla` |
| Variables y atributos | camelCase, nombres descriptivos | `idProducto`, `campoCodigo`, `productosMostrados` |
| Constantes | MAYUSCULAS con guion bajo | `PRECIO_MAXIMO`, `COLOR_ERROR` |

Las tablas y columnas de MySQL se usan como estan en el script (`PRODUCTO`, `ID_Producto`, `Codigo`, ...).

## Referencias del proyecto
- Prototipo: frontend/productos.html
- Base de datos: database/moto-mr.sql
- Tabla trabajada: PRODUCTO (ID_Producto, Codigo, Nombre, Categoria, Precio, Stock)
