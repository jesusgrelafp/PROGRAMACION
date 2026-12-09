package tema4.practica11;

/**
 * Práctica 13: un coche formado por un Motor (composición).
 * El Coche crea su propio Motor en el constructor: nadie de fuera crea
 * motores sueltos ni los comparte entre dos coches.
 */
public class Coche {

    private String marca;
    private String modelo;
    private Motor motor;

    public Coche(String marca, String modelo, int cilindrada, int potencia) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = new Motor(cilindrada, potencia);
    }

    public void arrancar() {
        System.out.println("El " + marca + " " + modelo + " arranca su motor de " + motor);
    }

    public void mostrarDatos() {
        System.out.println("**** COCHE ****");
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Motor: " + motor);
    }
}
