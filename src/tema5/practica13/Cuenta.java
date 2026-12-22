package tema5.practica13;

/** Cuenta bancaria genérica. Es abstracta: no se pueden crear objetos Cuenta directamente. */
public abstract class Cuenta {
    protected long numero;
    protected double saldo;
    protected Persona titular;

    public Cuenta(long numero, double saldo, Persona titular) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public long getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Persona getTitular() { return titular; }

    /** Suma la cantidad al saldo. */
    public void ingresar(double cantidad) {
        saldo += cantidad;
    }

    /**
     * Resta la cantidad del saldo.
     * @throws SaldoInsuficienteException si no se puede retirar esa cantidad
     */
    public abstract void retirar(double cantidad) throws SaldoInsuficienteException;

    /** Suma al saldo los intereses del tipo de cuenta. */
    public abstract void actualizarSaldo();
}
