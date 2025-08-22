package ejercicio2;

import java.util.ArrayList;

public class Cancha {
    private int numero;
    private String tipo;
    private int capacidadMaxima;
    private double costoPorHora;
    private ArrayList<Reserva> reservas;

    public Cancha(int numero, String tipo, int capacidadMaxima, double costoPorHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidadMaxima = capacidadMaxima;
        this.costoPorHora = costoPorHora;
        this.reservas = new ArrayList<>();
    }

    public int getNumero() {
        return this.numero;
    }

    public String getTipo() {
        return this.tipo;
    }

    public boolean esCompatible(SolicitudReserva s) {
        return s.getCantidadJugadores() <= capacidadMaxima && tipo.equalsIgnoreCase(s.getTipoCanchaPreferida());
    }

    public boolean tieneTraslape(String fecha, String inicio, String fin) {
        for (Reserva r : reservas) {
            if (r.getFecha().equals(fecha)) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarReserva(Reserva r) {
        if (!tieneTraslape(r.getFecha(), r.getHoraInicio(), r.getHoraFin())) {
            reservas.add(r);
            return true;
        }
        return false;
    }

    public ArrayList<Reserva> getReservas() {
        return this.reservas;
    }

    public double getCostoPorHora() {
        return this.costoPorHora;
    }

    public int getCapacidadMaxima() {
        return this.capacidadMaxima;
    }
}
