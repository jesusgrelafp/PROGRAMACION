package tema5.practica01;

/** Un EstudianteInternacional es un Estudiante que procede de otro país. */
public class EstudianteInternacional extends Estudiante {
    private String pais;

    public EstudianteInternacional() {
        System.out.println("Constructor de EstudianteInternacional");
    }

    public EstudianteInternacional(String nombre, String direccion, String centro, int curso, String pais) {
        super(nombre, direccion, centro, curso);
        this.pais = pais;
    }

    /**
     * Versión alternativa del apartado 5: como los atributos de Persona y Estudiante
     * son protected, la hija puede asignarlos directamente.
     */
    public EstudianteInternacional(String nombre, String pais) {
        super();                 // llama al constructor sin parámetros (muestra su mensaje)
        this.nombre = nombre;    // atributo protected heredado de Persona
        this.centro = "Sin asignar";
        this.pais = pais;
    }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    @Override
    public String toString() {
        return "EstudianteInternacional[nombre=" + nombre + ", centro=" + centro
                + ", curso=" + curso + ", pais=" + pais + "]";
    }
}
