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

## Requisitos
- JDK 11 o superior, con `javac` y `java` disponibles en `PATH`.
- MySQL Server activo y accesible desde el computador donde se ejecuta la aplicacion.
- El conector JDBC incluido en `lib/mysql-connector-j-8.4.0.jar`.

## Preparacion de MySQL
1. Importar `database/moto-mr.sql` para crear la base `moto_mr`, sus tablas y datos de prueba.
2. **Atencion:** el script elimina y vuelve a crear las tablas `CONTIENE`, `VENTA`, `PRODUCTO`, `CLIENTE` y `USUARIO`. Si se ejecuta otra vez, se pierden los datos guardados en ellas.
3. Configurar una cuenta MySQL propia para la aplicacion con permisos sobre `moto_mr`; no hace falta compartir una contrasena personal ni usar `root`. La cuenta que importa el SQL necesita permiso para crear la base y las tablas. Para ejecutar la aplicacion, basta con una cuenta que pueda consultar, insertar, actualizar y eliminar productos.

## Configuracion local
El archivo `db.properties` es local y no se incluye en Git para proteger las credenciales. Copia `db.properties.example` como `db.properties` en esta carpeta y reemplaza los valores con los de tu servidor:

```properties
host=localhost
puerto=3306
base=moto_mr
usuario=USUARIO_LOCAL
clave=CONTRASENA_LOCAL
```

Tambien se aceptan las variables de entorno `MOTOMR_DB_HOST`, `MOTOMR_DB_PUERTO`, `MOTOMR_DB_BASE`, `MOTOMR_DB_USUARIO` y `MOTOMR_DB_CLAVE`; si estan definidas, tienen prioridad sobre el archivo. Si MySQL esta en otro computador, configura `host` con su direccion y permite la conexion desde el equipo cliente. No publiques `db.properties` ni compartas tu contrasena personal.

## Ejecucion
- **Windows:** doble clic en `ejecutar.bat` desde esta carpeta.
- **Git Bash, Linux o macOS:** ejecutar `bash ejecutar.sh` desde esta carpeta.
- **NetBeans o Eclipse:** agregar el `.jar` de `lib/` como libreria y ejecutar `com.motomr.principal.Main`.

Los lanzadores compilan el codigo y abren la interfaz Swing. Si falla la conexion, comprueba que MySQL este activo, que la base y las tablas existan y que la cuenta configurada tenga acceso.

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
- Base de datos: database/moto-mr.sql
- Tabla trabajada: PRODUCTO (ID_Producto, Codigo, Nombre, Categoria, Precio, Stock)

## Guia breve de revision
1. Ejecutar la aplicacion y comprobar que aparezcan los productos de prueba.
2. Probar la busqueda por codigo o nombre.
3. Insertar un producto, editarlo y eliminarlo para revisar el CRUD.
4. Comprobar las validaciones de campos obligatorios, precio mayor que cero, stock entero no negativo y codigo no repetido.
