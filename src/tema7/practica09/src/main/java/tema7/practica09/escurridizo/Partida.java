package tema7.practica09.escurridizo;

/** Modelo: aciertos, velocidad y tiempo de la partida. */
public class Partida {

    public static final int ACIERTOS_PARA_GANAR = 5;

    private int aciertos;
    private long inicio;

    public void empezar() {
        aciertos = 0;
        inicio = System.nanoTime();
    }

    public void acertar()              { aciertos++; }
    public int getAciertos()           { return aciertos; }
    public boolean haTerminado()       { return aciertos >= ACIERTOS_PARA_GANAR; }
    public double getSegundos()        { return (System.nanoTime() - inicio) / 1e9; }

    /** Empieza en 1 movimiento por segundo y suma 0,5 con cada acierto. */
    public double getMovimientosPorSegundo() { return 1 + aciertos * 0.5; }
}
