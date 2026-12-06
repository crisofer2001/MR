package com.motomr.vista;

import com.motomr.dao.ProductoDAO;
import com.motomr.modelo.Producto;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Panel con la tabla de productos y el formulario para insertar, consultar,
 * actualizar y eliminar repuestos (operaciones CRUD) usando ProductoDAO.
 */
public class PanelProductos extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final String[] COLUMNAS = {"ID", "C\u00f3digo", "Producto", "Categor\u00eda", "Precio", "Stock"};
    private static final String[] CATEGORIAS = {"Transmision", "Frenos", "Motor", "Lubricantes", "Electrico", "Accesorios"};
    private static final Color COLOR_ERROR = new Color(0xB4, 0x23, 0x18);
    private static final Color COLOR_EXITO = new Color(0x11, 0x6A, 0x2B);
    private static final Color COLOR_INFORMACION = new Color(0x4A, 0x62, 0x83);
    private static final double PRECIO_MAXIMO = 99999999.99;

    private final ProductoDAO productoDAO;
    private final DefaultTableModel modeloTabla;
    private final JTable tablaProductos;
    private final JTextField campoBusqueda;
    private final JTextField campoCodigo;
    private final JTextField campoNombre;
    private final JTextField campoPrecio;
    private final JTextField campoStock;
    private final JComboBox<String> comboCategoria;
    private final JButton botonBuscar;
    private final JButton botonVerTodos;
    private final JButton botonInsertar;
    private final JButton botonActualizar;
    private final JButton botonEliminar;
    private final JButton botonLimpiar;
    private final JLabel etiquetaEstado;

    private List<Producto> productosMostrados;
    private int idSeleccionado;

    public PanelProductos(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
        this.productosMostrados = new ArrayList<>();
        this.idSeleccionado = 0;

        this.modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        this.tablaProductos = new JTable(modeloTabla);
        this.tablaProductos.setName("tablaProductos");

        this.campoBusqueda = crearCampo("campoBusqueda", 18);
        this.campoCodigo = crearCampo("campoCodigo", 15);
        this.campoNombre = crearCampo("campoNombre", 15);
        this.campoPrecio = crearCampo("campoPrecio", 15);
        this.campoStock = crearCampo("campoStock", 15);
        this.comboCategoria = new JComboBox<>(CATEGORIAS);
        this.comboCategoria.setEditable(true);
        this.comboCategoria.setName("comboCategoria");
        this.comboCategoria.setSelectedItem("");

        this.botonBuscar = crearBoton("Buscar", "botonBuscar");
        this.botonVerTodos = crearBoton("Ver todos", "botonVerTodos");
        this.botonInsertar = crearBoton("Insertar", "botonInsertar");
        this.botonActualizar = crearBoton("Actualizar", "botonActualizar");
        this.botonEliminar = crearBoton("Eliminar", "botonEliminar");
        this.botonLimpiar = crearBoton("Limpiar", "botonLimpiar");
        this.botonInsertar.setToolTipText("Para registrar un producto nuevo pulse Limpiar si hay uno seleccionado");

        this.etiquetaEstado = new JLabel(" ");
        this.etiquetaEstado.setName("etiquetaEstado");

        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        add(crearPanelBusqueda(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelFormulario(), BorderLayout.EAST);
        add(etiquetaEstado, BorderLayout.SOUTH);

        asignarEventos();
        actualizarBotones();
        cargarProductos();
    }

    // ---------- Construccion de la interfaz ----------

    private JTextField crearCampo(String nombre, int columnas) {
        JTextField campo = new JTextField(columnas);
        campo.setName(nombre);
        return campo;
    }

    private JButton crearBoton(String texto, String nombre) {
        JButton boton = new JButton(texto);
        boton.setName(nombre);
        return boton;
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panel.add(new JLabel("Buscar por nombre o c\u00f3digo:"));
        panel.add(campoBusqueda);
        panel.add(botonBuscar);
        panel.add(botonVerTodos);
        return panel;
    }

    private JScrollPane crearPanelTabla() {
        tablaProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaProductos.setRowHeight(24);
        tablaProductos.setFillsViewportHeight(true);
        return new JScrollPane(tablaProductos);
    }

    private JPanel crearPanelFormulario() {
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del producto"));
        agregarFila(formulario, 0, "C\u00f3digo", campoCodigo);
        agregarFila(formulario, 1, "Nombre", campoNombre);
        agregarFila(formulario, 2, "Categor\u00eda", comboCategoria);
        agregarFila(formulario, 3, "Precio", campoPrecio);
        agregarFila(formulario, 4, "Stock", campoStock);

        JPanel botones = new JPanel(new GridLayout(2, 2, 8, 8));
        botones.add(botonInsertar);
        botones.add(botonActualizar);
        botones.add(botonEliminar);
        botones.add(botonLimpiar);
        GridBagConstraints restricciones = new GridBagConstraints();
        restricciones.gridx = 0;
        restricciones.gridy = 5;
        restricciones.gridwidth = 2;
        restricciones.fill = GridBagConstraints.HORIZONTAL;
        restricciones.insets = new Insets(14, 6, 6, 6);
        formulario.add(botones, restricciones);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.add(formulario, BorderLayout.NORTH);
        contenedor.setPreferredSize(new Dimension(320, 0));
        return contenedor;
    }

    private void agregarFila(JPanel panel, int fila, String texto, Component campo) {
        GridBagConstraints etiqueta = new GridBagConstraints();
        etiqueta.gridx = 0;
        etiqueta.gridy = fila;
        etiqueta.anchor = GridBagConstraints.WEST;
        etiqueta.insets = new Insets(6, 6, 6, 6);
        panel.add(new JLabel(texto), etiqueta);

        GridBagConstraints entrada = new GridBagConstraints();
        entrada.gridx = 1;
        entrada.gridy = fila;
        entrada.weightx = 1.0;
        entrada.fill = GridBagConstraints.HORIZONTAL;
        entrada.insets = new Insets(6, 6, 6, 6);
        panel.add(campo, entrada);
    }

    private void asignarEventos() {
        botonBuscar.addActionListener(evento -> buscarProductos());
        campoBusqueda.addActionListener(evento -> buscarProductos());
        botonVerTodos.addActionListener(evento -> {
            campoBusqueda.setText("");
            cargarProductos();
        });
        botonInsertar.addActionListener(evento -> insertarProducto());
        botonActualizar.addActionListener(evento -> actualizarProducto());
        botonEliminar.addActionListener(evento -> eliminarProducto());
        botonLimpiar.addActionListener(evento -> limpiarFormulario());
        tablaProductos.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) {
                alSeleccionarFila();
            }
        });
    }

    // ---------- Operaciones CRUD ----------

    private void cargarProductos() {
        List<Producto> lista = productoDAO.listarProductos();
        mostrarEnTabla(lista);
        mostrarInformacion(lista.size() + " producto(s) registrados.");
    }

    private void buscarProductos() {
        String texto = campoBusqueda.getText().trim();
        List<Producto> lista = texto.isEmpty()
                ? productoDAO.listarProductos()
                : productoDAO.buscarPorTexto(texto);
        mostrarEnTabla(lista);
        mostrarInformacion(lista.size() + " resultado(s).");
    }

    private void insertarProducto() {
        Producto nuevo = leerFormulario(0);
        if (nuevo == null) {
            return;
        }
        if (productoDAO.insertarProducto(nuevo)) {
            limpiarFormulario();
            cargarProductos();
            mostrarExito("Producto guardado correctamente.");
        } else {
            mostrarError("No se pudo guardar. Verifique que el c\u00f3digo no est\u00e9 repetido y que MySQL est\u00e9 encendido.");
        }
    }

    private void actualizarProducto() {
        if (idSeleccionado == 0) {
            mostrarError("Seleccione un producto de la tabla.");
            return;
        }
        Producto cambios = leerFormulario(idSeleccionado);
        if (cambios == null) {
            return;
        }
        if (productoDAO.actualizarProducto(cambios)) {
            limpiarFormulario();
            cargarProductos();
            mostrarExito("Producto actualizado correctamente.");
        } else {
            mostrarError("No se pudo actualizar. Verifique que el c\u00f3digo no est\u00e9 repetido.");
        }
    }

    private void eliminarProducto() {
        if (idSeleccionado == 0) {
            mostrarError("Seleccione un producto de la tabla.");
            return;
        }
        if (!confirmarEliminacion(campoNombre.getText())) {
            return;
        }
        if (productoDAO.eliminarProducto(idSeleccionado)) {
            limpiarFormulario();
            cargarProductos();
            mostrarExito("Producto eliminado.");
        } else {
            mostrarError("No se pudo eliminar (puede estar registrado en una venta).");
        }
    }

    /**
     * Pide confirmacion antes de eliminar. Se puede sobrescribir en las pruebas.
     */
    protected boolean confirmarEliminacion(String nombreProducto) {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "\u00bfEliminar el producto \"" + nombreProducto + "\"?",
                "Confirmar eliminaci\u00f3n", JOptionPane.YES_NO_OPTION);
        return respuesta == JOptionPane.YES_OPTION;
    }

    // ---------- Manejo del formulario y la tabla ----------

    private Producto leerFormulario(int idProducto) {
        String codigo = campoCodigo.getText().trim();
        String nombre = campoNombre.getText().trim();
        Object itemCategoria = comboCategoria.getEditor().getItem();
        String categoria = itemCategoria == null ? "" : itemCategoria.toString().trim();

        if (!esTextoValido(codigo, 30)) {
            mostrarError("Ingrese el c\u00f3digo (obligatorio, m\u00e1ximo 30 caracteres).");
            campoCodigo.requestFocusInWindow();
            return null;
        }
        if (!esTextoValido(nombre, 150)) {
            mostrarError("Ingrese el nombre (obligatorio, m\u00e1ximo 150 caracteres).");
            campoNombre.requestFocusInWindow();
            return null;
        }
        if (!esTextoValido(categoria, 50)) {
            mostrarError("Ingrese la categor\u00eda (obligatoria, m\u00e1ximo 50 caracteres).");
            return null;
        }
        double precio = convertirPrecio(campoPrecio.getText());
        if (!(precio > 0 && precio <= PRECIO_MAXIMO)) {
            mostrarError("El precio debe ser un n\u00famero mayor a 0.");
            campoPrecio.requestFocusInWindow();
            return null;
        }
        int stock = convertirEntero(campoStock.getText());
        if (stock < 0) {
            mostrarError("El stock debe ser un n\u00famero entero de 0 en adelante.");
            campoStock.requestFocusInWindow();
            return null;
        }
        return new Producto(idProducto, codigo, nombre, categoria, precio, stock);
    }

    private void mostrarEnTabla(List<Producto> lista) {
        modeloTabla.setRowCount(0);
        productosMostrados = new ArrayList<>(lista);
        for (Producto producto : productosMostrados) {
            modeloTabla.addRow(new Object[]{
                producto.getIdProducto(),
                producto.getCodigo(),
                producto.getNombre(),
                producto.getCategoria(),
                formatearPrecio(producto.getPrecio()),
                producto.getStock()
            });
        }
    }

    private void alSeleccionarFila() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0 || fila >= productosMostrados.size()) {
            idSeleccionado = 0;
            actualizarBotones();
            return;
        }
        Producto producto = productosMostrados.get(fila);
        idSeleccionado = producto.getIdProducto();
        campoCodigo.setText(producto.getCodigo());
        campoNombre.setText(producto.getNombre());
        comboCategoria.setSelectedItem(producto.getCategoria());
        comboCategoria.getEditor().setItem(producto.getCategoria());
        campoPrecio.setText(String.valueOf(producto.getPrecio()));
        campoStock.setText(String.valueOf(producto.getStock()));
        actualizarBotones();
    }

    private void limpiarFormulario() {
        tablaProductos.clearSelection();
        idSeleccionado = 0;
        campoCodigo.setText("");
        campoNombre.setText("");
        comboCategoria.setSelectedItem("");
        comboCategoria.getEditor().setItem("");
        campoPrecio.setText("");
        campoStock.setText("");
        actualizarBotones();
    }

    private void actualizarBotones() {
        boolean haySeleccion = idSeleccionado != 0;
        botonInsertar.setEnabled(!haySeleccion);
        botonActualizar.setEnabled(haySeleccion);
        botonEliminar.setEnabled(haySeleccion);
    }

    // ---------- Utilidades ----------

    private boolean esTextoValido(String texto, int maximo) {
        return !texto.isEmpty() && texto.length() <= maximo;
    }

    private double convertirPrecio(String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int convertirEntero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String formatearPrecio(double precio) {
        return String.format("$%,.0f", precio);
    }

    private void mostrarError(String mensaje) {
        etiquetaEstado.setForeground(COLOR_ERROR);
        etiquetaEstado.setText(mensaje);
    }

    private void mostrarExito(String mensaje) {
        etiquetaEstado.setForeground(COLOR_EXITO);
        etiquetaEstado.setText(mensaje);
    }

    private void mostrarInformacion(String mensaje) {
        etiquetaEstado.setForeground(COLOR_INFORMACION);
        etiquetaEstado.setText(mensaje);
    }
}
