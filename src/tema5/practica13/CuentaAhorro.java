package tema5.practica13;

public class CuentaAhorro extends Cuenta {
    private double interes;        // variable, en tanto por uno (0.02 = 2 %)
    private double saldoMinimo;

    public CuentaAhorro(long numero, double saldo, Persona titular, double interes, double saldoMinimo) {
        super(numero, saldo, titular);
        this.interes = interes;
        this.saldoMinimo = saldoMinimo;
    }

    public void setInteres(double interes) {
        this.interes = interes;
    }

    /** No se puede retirar si el saldo queda por debajo del mínimo. */
    @Override
    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (saldo - cantidad < saldoMinimo) {
            throw new SaldoInsuficienteException(numero, saldo,
                    "retirar " + cantidad + " € deja el saldo por debajo del mínimo de " + saldoMinimo + " €");
        }
        saldo -= cantidad;
    }

    @Override
    public void actualizarSaldo() {
        saldo += saldo * interes;
    }

    @Override
    public String toString() {
        return String.format("Cuenta de ahorro %d | %s | saldo %.2f € | interés %.1f %% | mínimo %.2f €",
                numero, titular, saldo, interes * 100, saldoMinimo);
    }
}
