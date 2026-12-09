package tema4.practica13;

/** Práctica 13: el motor de un coche (cilindrada y potencia fijas desde que se crea). */
public class Motor {

    private int cilindrada;   // en cc
    private int potencia;     // en CV

    public Motor(int cilindrada, int potencia) {
        this.cilindrada = cilindrada;
        this.potencia = potencia;
    }

    public int getCilindrada() { return cilindrada; }
    public int getPotencia() { return potencia; }

    @Override
    public String toString() {
        return cilindrada + "cc y " + potencia + "CV";
    }
}
