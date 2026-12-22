package tema5.practica01;

/**
 * Clase base de la jerarquía de la Práctica 1.
 * Los atributos son protected para que las clases hijas puedan acceder a ellos (apartado 5).
 */
public class Persona {
    protected String nombre;
    protected String direccion;

    /** Constructor sin parámetros (apartado 4). */
    public Persona() {
        System.out.println("Constructor de Persona");
    }

    /** Constructor con parámetros (apartado 5). */
    public Persona(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    @Override
    public String toString() {
        return "Persona[nombre=" + nombre + ", direccion=" + direccion + "]";
    }
}
