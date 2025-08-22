package ejercicio2;

public class ReglasDelComplejo {
    private int horaInicioHabil = 7;
    private int horaFinHabil = 22;
    private double porcentajeDeposito = 0.2;

    public boolean esHorarioValido(int inicio, int fin) {
        return inicio >= horaInicioHabil && fin <= horaFinHabil;
    }

    public boolean requiereDeposito() {
        return true;
    }

    public double getPorcentajeDeposito() {
        return porcentajeDeposito;
    }

    public int getHoraInicioHabil() { return horaInicioHabil; }
    public int getHoraFinHabil() { return horaFinHabil; }

}
