package tema5.practica08;

public class Persona {
    protected String nombre;
    protected String direccion;

    public Persona(String nombre, String direccion) {
        this.nombre = nombre;              // breakpoint 1 (se ejecuta primero)
        this.direccion = direccion;
    }
}
