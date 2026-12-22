package tema5.practica02;

public class EstudianteInternacional extends Estudiante {
    public EstudianteInternacional(String nombre) { super(nombre); }

    @Override
    public void miMetodo(String texto) {
        System.out.println("EstudianteInternacional: " + texto);
    }

    public static void metodoEstatico() {
        System.out.println("metodoEstatico() de EstudianteInternacional");
    }
}
