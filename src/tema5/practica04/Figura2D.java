package tema5.practica04;

/** Figura de dos dimensiones (clase abstracta de los ejemplos de la UD5). */
public abstract class Figura2D {
    private int numeroLados;

    public Figura2D(int numeroLados) {
        this.numeroLados = numeroLados;
    }

    public int getNumeroLados() {
        return numeroLados;
    }

    public abstract double area();
}
