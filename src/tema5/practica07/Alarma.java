package tema5.practica07;

/**
 * Composición: una Alarma TIENE UN Sensor y UN Timbre.
 */
public class Alarma {
    protected Sensor sensor;
    protected Timbre timbre;
    protected double umbral;

    public Alarma(Sensor sensor, double umbral) {
        this.sensor = sensor;
        this.timbre = new Timbre();
        this.umbral = umbral;
    }

    /**
     * Activa el timbre si el valor del sensor supera el umbral y lo desactiva si no.
     * @return true si la alarma ha saltado
     */
    public boolean comprobar() {
        boolean salta = sensor.getValor() > umbral;
        if (salta) {
            timbre.activar();
        } else {
            timbre.desactivar();
        }
        return salta;
    }
}
