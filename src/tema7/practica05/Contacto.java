package tema7.practica05;

import java.io.Serializable;

/** Práctica 05.1: datos de un contacto. */
public class Contacto implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final String telefono;
    private final String correo;

    public Contacto(String nombre, String telefono, String correo) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getNombre()   { return nombre; }
    public String getTelefono() { return telefono; }
    public String getCorreo()   { return correo; }

    @Override
    public String toString() {
        return nombre + " - " + telefono + " - " + correo;
    }
}
