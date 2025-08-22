package ejercicio2;

import javax.swing.SwingUtilities;

public class Main {
        public static void main(String[] args) {
        Controlador c = new Controlador();
        c.cargarCanchasIniciales();
        SwingUtilities.invokeLater(() -> {
            new Vista(c).setVisible(true);
        });
    }
}
