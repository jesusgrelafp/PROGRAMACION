package tema7.practica09.contador;

/** Modelo: garantiza que el valor nunca sea negativo. */
public class Contador {

    private int valor = 0;

    public void incrementar()  { valor++; }
    public void decrementar()  { if (valor > 0) valor--; }
    public void reiniciar()    { valor = 0; }
    public int getValor()      { return valor; }
}
