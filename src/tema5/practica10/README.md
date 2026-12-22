# Práctica 10: Logaritmo (captura de excepciones)

## Apartado 1: sin capturar excepciones

Si el `main` no tuviera `try-catch`, al ejecutarlo:

| Ejecución | Excepción |
|---|---|
| `java Logaritmo` (sin argumentos) | `ArrayIndexOutOfBoundsException: Index 0 out of bounds for length 0` |
| `java Logaritmo hola` | `NumberFormatException: For input string: "hola"` |
| `java Logaritmo 10` | Ninguna: `ln(10.0) = 2.302585092994046` |

## Apartados 2 y 3: con try-catch-finally

```
$ java Logaritmo
Error: falta el argumento. Uso: java Logaritmo <número>
Fin del programa

$ java Logaritmo hola
Error: "hola" no es un número
Fin del programa

$ java Logaritmo 10
ln(10.0) = 2.302585092994046
Fin del programa
```

El bloque `finally` se ejecuta siempre, haya excepción o no.

Con `java Logaritmo -5` no salta ninguna excepción: `Math.log` devuelve `NaN`. Esto se resuelve en la Práctica 11.
