package tema5.practica02;

public class Estudiante extends Persona {
    public Estudiante(String nombre) { super(nombre); }

    @Override
    public void miMetodo(String texto) {
        System.out.println("Estudiante: " + texto);
    }

    public static void metodoEstatico() {
        System.out.println("metodoEstatico() de Estudiante");
    }
}
