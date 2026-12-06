package com.motomr.util;

/**
 * Utilidades para mostrar texto de forma segura en las paginas JSP.
 */
public final class Texto {

    private Texto() {
    }

    /**
     * Reemplaza los caracteres especiales de HTML para evitar inyeccion de codigo (XSS).
     */
    public static String escapar(String valor) {
        if (valor == null) {
            return "";
        }
        StringBuilder resultado = new StringBuilder(valor.length());
        for (char caracter : valor.toCharArray()) {
            switch (caracter) {
                case '&':
                    resultado.append("&amp;");
                    break;
                case '<':
                    resultado.append("&lt;");
                    break;
                case '>':
                    resultado.append("&gt;");
                    break;
                case '"':
                    resultado.append("&quot;");
                    break;
                case '\'':
                    resultado.append("&#39;");
                    break;
                default:
                    resultado.append(caracter);
            }
        }
        return resultado.toString();
    }
}
