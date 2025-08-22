package ejercicio2;

import java.util.ArrayList;

public class Controlador {
    private ArrayList<Cancha> canchas = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private ListaEspera listaEspera = new ListaEspera();
    private ReglasDelComplejo reglas = new ReglasDelComplejo();
    private int nextIdSolicitud = 1;
    private int nextIdReserva = 1;

    public void cargarCanchasIniciales() {
        canchas.add(new Cancha(1, "Futbol", 22, 100));
        canchas.add(new Cancha(2, "Baloncesto", 10, 70));
        canchas.add(new Cancha(3, "Tenis", 4, 50));
        canchas.add(new Cancha(4, "Futbol", 22, 120));
    }

    public SolicitudReserva registrarSolicitud(Organizador org, String nombreEvento, String tipoEvento,
                                               String fecha, String inicio, String fin, int jugadores, String tipoCancha) {
        SolicitudReserva s = new SolicitudReserva(nextIdSolicitud++, org, nombreEvento, tipoEvento, fecha,
                                                  inicio, fin, jugadores, tipoCancha);
        listaEspera.agregar(s);
        return s;
    }

    public String intentarAsignar() {
        if (listaEspera.estaVacia()) return "No hay solicitudes en espera.";

        SolicitudReserva s = listaEspera.obtenerPrimera();

        try {
            int horaIni = Integer.parseInt(s.getHoraInicio());
            int horaFin = Integer.parseInt(s.getHoraFin());
            if (!reglas.esHorarioValido(horaIni, horaFin)) {
                listaEspera.agregar(s);
                return "Solicitud " + s.getIdSolicitud() + " rechazada: horario fuera de rango.";
            }
        } catch (NumberFormatException e) {
            return "Error en formato de hora para solicitud " + s.getIdSolicitud();
        }

        for (Cancha c : canchas) {
            if (c.esCompatible(s) && !c.tieneTraslape(s.getFecha(), s.getHoraInicio(), s.getHoraFin())) {
                Reserva r = new Reserva(nextIdReserva++, c, s);
                r.setDepositoPagado(reglas.requiereDeposito()); 
                reservas.add(r);
                c.agregarReserva(r);
                return "Reserva confirmada en cancha " + c.getNumero() + " para " + s.getNombreEvento();
            }
        }

        listaEspera.agregar(s);
        return "No hay cancha disponible para la solicitud " + s.getIdSolicitud();
    }

    public ArrayList<Reserva> getReservas() {
        return reservas;
    }
}
