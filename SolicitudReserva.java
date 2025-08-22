package ejercicio2;

public class SolicitudReserva {
    private int idSolicitud;
    private Organizador organizador;
    private String nombreEvento;
    private String tipoEvento;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private int cantidadJugadores;
    private String tipoCanchaPreferida;

    public SolicitudReserva(int idSolicitud, Organizador organizador, String nombreEvento, String tipoEvento, String fecha, String horaInicio, String horaFin, int cantidadJugadores, String tipoCanchaPreferida) {
        this.idSolicitud = idSolicitud;
        this.organizador = organizador;
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.cantidadJugadores = cantidadJugadores;
        this.tipoCanchaPreferida = tipoCanchaPreferida;
    }

    public int getIdSolicitud() { 
        return this.idSolicitud; 
    }

    public String getTipoEvento() {
        return tipoEvento;
    }

    public Organizador getOrganizador() { 
        return this.organizador; 
    }

    public String getNombreEvento() { 
        return this.nombreEvento; 
    }

    public String getFecha() { 
        return this.fecha; 
    }

    public String getHoraInicio() { 
        return this.horaInicio; 
    
    }

    public String getHoraFin() { 
        return this.horaFin; 
    }

    public int getCantidadJugadores() { 
        return this.cantidadJugadores; 
    }

    public String getTipoCanchaPreferida() { 
        return this.tipoCanchaPreferida; 
    }

    public double calcularDuracionHoras() {
        return 1.0; 
    }
}
