package tema5.practica07;

/** Sensor que devuelve el valor que mide. */
public class Sensor {
    private double valor;

    public double getValor() {
        return valor;
    }

    /** Para hacer pruebas: simula una nueva medida. */
    public void setValor(double valor) {
        this.valor = valor;
    }
}
