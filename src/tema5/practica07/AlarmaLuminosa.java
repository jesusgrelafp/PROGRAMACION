package tema5.practica07;

/**
 * Herencia: una AlarmaLuminosa ES UNA Alarma.
 * Composición: además TIENE UNA Luz.
 */
public class AlarmaLuminosa extends Alarma {
    private Luz luz;

    public AlarmaLuminosa(Sensor sensor, double umbral) {
        super(sensor, umbral);
        this.luz = new Luz();
    }

    @Override
    public boolean comprobar() {
        boolean salta = super.comprobar();   // reutiliza el comportamiento del timbre
        if (salta) {
            luz.encender();
        } else {
            luz.apagar();
        }
        return salta;
    }
}
