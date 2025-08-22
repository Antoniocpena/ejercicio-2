package ejercicio2;

public class Reserva {
    private int idReserva;
    private Cancha cancha;
    private SolicitudReserva solicitudOrigen;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private double horas;
    private double costoTotal;
    private boolean depositoPagado;
    private String estado;

    public Reserva(int idReserva, Cancha cancha, SolicitudReserva solicitud) {
        this.idReserva = idReserva;
        this.cancha = cancha;
        this.solicitudOrigen = solicitud;
        this.fecha = solicitud.getFecha();
        this.horaInicio = solicitud.getHoraInicio();
        this.horaFin = solicitud.getHoraFin();
        this.horas = solicitud.calcularDuracionHoras();
        this.costoTotal = cancha.getCostoPorHora() * horas;
        this.depositoPagado = false;
        this.estado = "Activo";
    }

    public int getIdReserva() { return idReserva; }
    public Cancha getCancha() { return cancha; }
    public SolicitudReserva getSolicitudOrigen() { return solicitudOrigen; }
    public String getFecha() { return fecha; }
    public String getHoraInicio() { return horaInicio; }
    public String getHoraFin() { return horaFin; }
    public double getCostoTotal() { return costoTotal; }
    public String getEstado() { return estado; }
    public boolean isDepositoPagado() { return depositoPagado; }

    public void setDepositoPagado(boolean depositoPagado) {
        this.depositoPagado = depositoPagado;
    }

    public void marcarCancelada() {
        estado = "Cancelado";
    }
}
