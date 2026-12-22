package tema5.practica08;

public class EstudianteInternacional extends Estudiante {
    private String pais;

    public EstudianteInternacional(String nombre, String direccion, String centro, int curso, String pais) {
        super(nombre, direccion, centro, curso);
        this.pais = pais;                  // breakpoint 3 (se ejecuta el último)
    }
}
