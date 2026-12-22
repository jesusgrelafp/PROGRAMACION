# Práctica 13: Cuentas bancarias

Diseño:

```
Persona                     SaldoInsuficienteException extends Exception
   ▲ (tiene un titular)
Cuenta (abstracta)
 ├── CuentaCorriente        interés fijo del 1,5 %
 └── CuentaAhorro           interés variable y saldo mínimo
```

- `Cuenta` es **abstracta**. Implementa `ingresar()` y deja `retirar()` y `actualizarSaldo()` como métodos abstractos, porque cada tipo de cuenta los hace de una forma.
- `retirar()` declara `throws SaldoInsuficienteException`. Al ser una excepción **verificada**, el `main` está obligado a capturarla.
- El `main` guarda las cuentas en un `ArrayList<Cuenta>` y llama a `actualizarSaldo()` sin saber de qué tipo es cada una (**polimorfismo**).

Salida esperada:

```
=== Ingresos y retiradas ===
Error: Cuenta 1001: no hay saldo suficiente para retirar 1000.0 € (saldo disponible: 700,00 €)
Retirada de 500.0 € en la cuenta 2001: OK
Error: Cuenta 2002: retirar 300.0 € deja el saldo por debajo del mínimo de 1000.0 € (saldo disponible: 1200,00 €)
```

El separador decimal (coma o punto) depende de la configuración regional del equipo.
