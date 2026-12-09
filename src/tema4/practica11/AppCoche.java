package tema4.practica11;

/** Práctica 13: prueba de Coche y Motor. */
public class AppCoche {

    public static void main(String[] args) {
        Coche coche1 = new Coche("Seat", "Ibiza", 1200, 90);
        Coche coche2 = new Coche("Toyota", "Corolla", 1800, 140);

        coche1.arrancar();
        coche1.mostrarDatos();

        System.out.println();

        coche2.arrancar();
        coche2.mostrarDatos();
    }
}
