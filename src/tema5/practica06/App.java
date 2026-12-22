package tema5.practica06;

/** Práctica 6: prueba de todas las operaciones de PuertaCoche. */
public class App {
    public static void main(String[] args) {
        PuertaCoche puerta = new PuertaCoche("Puerta delantera izquierda", 25.5, 340);
        puerta.mostrar();

        puerta.abrir();
        puerta.bloquear();        // no se puede: está abierta
        puerta.cerrar();
        puerta.bloquear();
        puerta.abrir();           // no se puede: está bloqueada
        puerta.desbloquear();
        puerta.abrir();

        puerta.activarAlarma();
        System.out.println("¿Alarma activada? " + puerta.alarmaActivada());
        puerta.desactivarAlarma();
        System.out.println("¿Alarma activada? " + puerta.alarmaActivada());

        // Una misma clase se puede usar a través de cualquiera de sus tipos
        Puerta comoPuerta = puerta;
        Alarma comoAlarma = puerta;
        ComponenteCoche comoComponente = puerta;
        comoPuerta.cerrar();
        comoAlarma.activarAlarma();
        comoComponente.mostrar();
    }
}
