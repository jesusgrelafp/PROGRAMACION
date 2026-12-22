package tema5.practica06;

/** Una puerta que además se puede bloquear. Una interfaz puede extender a otra. */
public interface PuertaBloqueable extends Puerta {
    void bloquear();
    void desbloquear();
}
