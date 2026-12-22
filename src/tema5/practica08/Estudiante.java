package tema5.practica08;

public class Estudiante extends Persona {
    protected String centro;
    protected int curso;

    public Estudiante(String nombre, String direccion, String centro, int curso) {
        super(nombre, direccion);
        this.centro = centro;              // breakpoint 2
        this.curso = curso;
    }
}
