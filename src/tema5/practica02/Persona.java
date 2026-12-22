package tema5.practica02;

/** Jerarquía de la Práctica 1 ampliada con miMetodo() y un metodo static. */
public class Persona {
    protected String nombre;

    public Persona(String nombre) { this.nombre = nombre; }

    public String getNombre() { return nombre; }

    /** Apartado 1: metodo de instancia que las hijas sobrescriben. */
    public void miMetodo(String texto) {
        System.out.println("Persona: " + texto);
    }

    /** Apartado 3: metodo static. Las hijas lo ocultan, no lo sobrescriben. */
    public static void metodoEstatico() {
        System.out.println("metodoEstatico() de Persona");
    }
}
