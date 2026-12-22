package tema5.practica05;

public class Profesor extends Persona {
    public Profesor(String nombre) { super(nombre); }

    @Override
    public void miMetodo(String texto) {    // falla si miMetodo() es final en Persona
        System.out.println("Profesor: " + texto);
    }
}
