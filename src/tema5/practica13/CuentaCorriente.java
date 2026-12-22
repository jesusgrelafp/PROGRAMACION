package tema5.practica13;

public class CuentaCorriente extends Cuenta {
    /** Interés fijo del 1,5 %. */
    private static final double INTERES = 0.015;

    public CuentaCorriente(long numero, double saldo, Persona titular) {
        super(numero, saldo, titular);
    }

    @Override
    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException(numero, saldo, "no hay saldo suficiente para retirar " + cantidad + " €");
        }
        saldo -= cantidad;
    }

    @Override
    public void actualizarSaldo() {
        saldo += saldo * INTERES;
    }

    @Override
    public String toString() {
        return String.format("Cuenta corriente %d | %s | saldo %.2f €", numero, titular, saldo);
    }
}
