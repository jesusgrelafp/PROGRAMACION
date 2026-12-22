package tema5.practica06;

/**
 * Hereda de una clase (ComponenteCoche) e implementa dos interfaces.
 * Al implementar PuertaBloqueable también debe implementar los métodos de Puerta.
 */
public class PuertaCoche extends ComponenteCoche implements PuertaBloqueable, Alarma {
    private boolean bloqueada;
    private boolean abierta;
    private boolean alarma;

    public PuertaCoche(String descripcion, double peso, double coste) {
        super(descripcion, peso, coste);
    }

    @Override
    public void abrir() {
        if (bloqueada) {
            System.out.println("No se puede abrir: la puerta está bloqueada");
        } else {
            abierta = true;
            System.out.println("Puerta abierta");
        }
    }

    @Override
    public void cerrar() {
        abierta = false;
        System.out.println("Puerta cerrada");
    }

    @Override
    public void bloquear() {
        if (abierta) {
            System.out.println("Cierra la puerta antes de bloquearla");
        } else {
            bloqueada = true;
            System.out.println("Puerta bloqueada");
        }
    }

    @Override
    public void desbloquear() {
        bloqueada = false;
        System.out.println("Puerta desbloqueada");
    }

    @Override
    public boolean alarmaActivada() {
        return alarma;
    }

    @Override
    public void activarAlarma() {
        alarma = true;
        System.out.println("Alarma activada");
    }

    @Override
    public void desactivarAlarma() {
        alarma = false;
        System.out.println("Alarma desactivada");
    }

    public boolean isBloqueada() {
        return bloqueada;
    }
}
