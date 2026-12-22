package tema5.practica13;

/** Excepción verificada: se lanza cuando una retirada no se puede realizar por falta de saldo. */
public class SaldoInsuficienteException extends Exception {
    private final long numeroCuenta;
    private final double saldo;

    public SaldoInsuficienteException(long numeroCuenta, double saldo, String motivo) {
        super(String.format("Cuenta %d: %s (saldo disponible: %.2f €)", numeroCuenta, motivo, saldo));
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public long getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
}
