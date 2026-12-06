package com.motomr.vista;

import com.motomr.dao.ProductoDAO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Ventana principal del modulo de inventario de Moto MR.
 */
public class VentanaProductos extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color COLOR_ENCABEZADO = new Color(0x08, 0x4F, 0xB0);

    public VentanaProductos() {
        super("Moto MR - Inventario de repuestos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(crearEncabezado(), BorderLayout.NORTH);
        add(new PanelProductos(new ProductoDAO()), BorderLayout.CENTER);
        setMinimumSize(new Dimension(900, 520));
        setSize(1020, 580);
        setLocationRelativeTo(null);
    }

    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 10));
        encabezado.setBackground(COLOR_ENCABEZADO);
        JLabel titulo = new JLabel("Moto MR POS  |  Inventario de repuestos");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 18f));
        encabezado.add(titulo);
        return encabezado;
    }
}
