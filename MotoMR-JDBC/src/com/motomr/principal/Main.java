package com.motomr.principal;

import com.motomr.conexion.ConexionBD;
import com.motomr.vista.VentanaProductos;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Punto de entrada del modulo de inventario de Moto MR (interfaz grafica).
 */
public class Main {

    public static void main(String[] args) {
        configurarEstilo();
        String error = ConexionBD.verificarConexion();
        if (error != null) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos.\n" + error
                    + "\n\nRevise que MySQL est\u00e9 encendido, los datos de db.properties,"
                    + "\nque la base moto_mr exista y que el conector est\u00e9 en la carpeta lib.",
                    "Moto MR", JOptionPane.ERROR_MESSAGE);
            return;
        }
        SwingUtilities.invokeLater(() -> new VentanaProductos().setVisible(true));
    }

    private static void configurarEstilo() {
        try {
            UIManager.put("nimbusBase", new Color(0x08, 0x4F, 0xB0));
            UIManager.put("control", new Color(0xF2, 0xF7, 0xFE));
            for (UIManager.LookAndFeelInfo estilo : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(estilo.getName())) {
                    UIManager.setLookAndFeel(estilo.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // Si no se puede aplicar el estilo, se usa el que trae Java por defecto
        }
    }
}
