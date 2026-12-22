package tema5.practica01;

/** Un Estudiante es una Persona que estudia en un centro y en un curso. */
public class Estudiante extends Persona {
    protected String centro;
    protected int curso;

    public Estudiante() {
        // super();  <- Java lo añade automáticamente
        System.out.println("Constructor de Estudiante");
    }

    public Estudiante(String nombre, String direccion, String centro, int curso) {
        super(nombre, direccion);          // inicializa los atributos heredados
        this.centro = centro;
        this.curso = curso;
    }

    public String getCentro() { return centro; }
    public void setCentro(String centro) { this.centro = centro; }
    public int getCurso() { return curso; }
    public void setCurso(int curso) { this.curso = curso; }

    @Override
    public String toString() {
        return "Estudiante[nombre=" + nombre + ", direccion=" + direccion
                + ", centro=" + centro + ", curso=" + curso + "]";
    }
}
