package tema5.practica01;

/** Un Profesor es una Persona que imparte una asignatura. */
public class Profesor extends Persona {
    private String asignatura;

    public Profesor() {
        System.out.println("Constructor de Profesor");
    }

    public Profesor(String nombre, String direccion, String asignatura) {
        super(nombre, direccion);
        this.asignatura = asignatura;
    }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    @Override
    public String toString() {
        return "Profesor[nombre=" + nombre + ", direccion=" + direccion + ", asignatura=" + asignatura + "]";
    }
}
