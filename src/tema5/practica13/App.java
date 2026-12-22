package tema5.practica13;

import java.util.ArrayList;

/** Práctica 13: cuentas bancarias con herencia, clases abstractas y excepciones. */
public class App {
    public static void main(String[] args) {
        Persona ana = new Persona("Ana", "Pérez López", "12345678Z");
        Persona luis = new Persona("Luis", "García Souto", "87654321X");

        ArrayList<Cuenta> cuentas = new ArrayList<>();
        cuentas.add(new CuentaCorriente(1001, 500, ana));
        cuentas.add(new CuentaAhorro(2001, 3000, ana, 0.02, 1000));
        cuentas.add(new CuentaAhorro(2002, 1200, luis, 0.03, 1000));

        System.out.println("=== Estado inicial ===");
        cuentas.forEach(System.out::println);

        System.out.println("\n=== Ingresos y retiradas ===");
        cuentas.get(0).ingresar(200);
        double[] retiradas = {1000, 500, 300};
        for (int i = 0; i < cuentas.size(); i++) {
            Cuenta c = cuentas.get(i);
            try {
                c.retirar(retiradas[i]);
                System.out.println("Retirada de " + retiradas[i] + " € en la cuenta " + c.getNumero() + ": OK");
            } catch (SaldoInsuficienteException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("\n=== Actualizar saldos (polimorfismo) ===");
        ((CuentaAhorro) cuentas.get(2)).setInteres(0.05);
        for (Cuenta c : cuentas) {
            c.actualizarSaldo();   // cada tipo de cuenta aplica su interés
            System.out.println(c);
        }
    }
}
