package ejercicio2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Vista extends JFrame {
    private Controlador gestor;

    public Vista(Controlador gestor) {
        this.gestor = gestor;
        setTitle("Gestión de Canchas");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));

        JButton btnRegistrar = new JButton("Registrar nueva solicitud");
        JButton btnAsignar = new JButton("Intentar asignar cancha");
        JButton btnMostrar = new JButton("Mostrar reservas");

        panel.add(btnRegistrar);
        panel.add(btnAsignar);
        panel.add(btnMostrar);

        add(panel);

        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrarSolicitudGUI();
            }
        });

        btnAsignar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String resultado = gestor.intentarAsignar();
                JOptionPane.showMessageDialog(null, resultado);
            }
        });

        btnMostrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarReservasGUI();
            }
        });
    }

    private void registrarSolicitudGUI() {
        JTextField nombre = new JTextField();
        JTextField doc = new JTextField();
        JTextField tel = new JTextField();
        JTextField correo = new JTextField();
        JTextField evento = new JTextField();
        JTextField tipoEvento = new JTextField();
        JTextField fecha = new JTextField();
        JTextField inicio = new JTextField();
        JTextField fin = new JTextField();
        JTextField jugadores = new JTextField();
        JTextField tipoCancha = new JTextField();

        Object[] message = {
                "Nombre del organizador:", nombre,
                "Documento:", doc,
                "Teléfono:", tel,
                "Correo:", correo,
                "Nombre del evento:", evento,
                "Tipo de evento:", tipoEvento,
                "Fecha (dd/mm/aaaa):", fecha,
                "Hora inicio:", inicio,
                "Hora fin:", fin,
                "Cantidad de jugadores:", jugadores,
                "Tipo de cancha:", tipoCancha
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Registrar Solicitud", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Organizador org = new Organizador(nombre.getText(), doc.getText(), tel.getText(), correo.getText());
                int cantJugadores = Integer.parseInt(jugadores.getText());
                SolicitudReserva s = gestor.registrarSolicitud(org, evento.getText(), tipoEvento.getText(),
                        fecha.getText(), inicio.getText(), fin.getText(), cantJugadores, tipoCancha.getText());
                JOptionPane.showMessageDialog(null, "Solicitud registrada con ID " + s.getIdSolicitud());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Cantidad de jugadores inválida.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void mostrarReservasGUI() {
        ArrayList<Reserva> reservas = gestor.getReservas();
        if (reservas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay reservas confirmadas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Reserva r : reservas) {
            sb.append("Reserva ").append(r.getIdReserva())
                    .append(": ").append(r.getSolicitudOrigen().getNombreEvento())
                    .append(" (").append(r.getSolicitudOrigen().getTipoEvento()).append(")")
                    .append(" en cancha ").append(r.getCancha().getNumero())
                    .append(" el ").append(r.getFecha())
                    .append(" (costo: Q").append(r.getCostoTotal()).append(") ")
                    .append(r.isDepositoPagado() ? "[Depósito pagado]" : "[Pendiente de depósito]")
                    .append("\n");
        }
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(350, 200));
        JOptionPane.showMessageDialog(null, scroll, "Reservas", JOptionPane.INFORMATION_MESSAGE);
    }

}
