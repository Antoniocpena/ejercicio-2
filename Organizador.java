package ejercicio2;

public class Organizador {
    private String nombre;
    private String documento;
    private String telefono;
    private String correo;

    public Organizador(String nombre, String documento, String telefono, String correo) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre() { 
        return this.nombre; 
    }

    public String getDocumento() {
        return this.documento;
    }

    public String getTelefono() { 
        return this.telefono;
    }

    public String getCorreo() { 
        return this.correo; 
    }
}
