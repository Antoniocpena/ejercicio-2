package ejercicio2;

import java.util.LinkedList;
import java.util.Queue;

public class ListaEspera {
    private Queue<SolicitudReserva> pendientes;

    public ListaEspera() {
        pendientes = new LinkedList<>();
    }

    public void agregar(SolicitudReserva s) {
        pendientes.add(s);
    }

    public SolicitudReserva obtenerPrimera() {
        return pendientes.poll();
    }

    public boolean estaVacia() {
        return pendientes.isEmpty();
    }
}
