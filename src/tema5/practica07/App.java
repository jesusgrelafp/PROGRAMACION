package tema5.practica07;

/** Práctica 7: alarma con herencia y composición. */
public class App {
    public static void main(String[] args) {
        Sensor sensor = new Sensor();
        Alarma alarma = new Alarma(sensor, 50);
        Alarma luminosa = new AlarmaLuminosa(sensor, 50);   // polimorfismo

        double[] medidas = {20, 75};
        for (double m : medidas) {
            sensor.setValor(m);
            System.out.println("Medida: " + m);
            System.out.println(" Alarma:");
            alarma.comprobar();
            System.out.println(" AlarmaLuminosa:");
            luminosa.comprobar();
        }
    }
}
