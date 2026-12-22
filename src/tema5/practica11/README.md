# Práctica 11: Lanzar excepciones y excepciones propias

## Apartado 1
La excepción adecuada es **`IllegalArgumentException`**, del paquete `java.lang`. Hereda de `RuntimeException` y se usa cuando un método recibe un argumento no válido.

## Apartado 2: ver `LogaritmoRuntime.java`
Si el `main` no la captura, la excepción se propaga hasta la JVM. El programa termina y muestra la traza:

```
2.302585092994046
Exception in thread "main" java.lang.IllegalArgumentException: El valor debe ser mayor que 0: -5.0
	at tema5.practica11.LogaritmoRuntime.logaritmo(LogaritmoRuntime.java:12)
	at tema5.practica11.LogaritmoRuntime.main(LogaritmoRuntime.java:19)
```

## Apartado 3
Al cambiarla por `ParametroIncorrectoException extends Exception` deja de compilar:

```
error: unreported exception ParametroIncorrectoException; must be caught or declared to be thrown
```

Es una excepción **verificada**, así que el compilador obliga a declararla con `throws` en `logaritmo()` y a capturarla con `try-catch` en el `main`. Si no, también habría que declararla en el `main`.

## Apartado 4: ver `Logaritmo.java`
La `NumberFormatException` se captura dentro de `logaritmo()` y se lanza en su lugar una `ParametroIncorrectoException`. La original se pasa como **causa** al constructor `(String, Throwable)`:

```
ln(10) = 2.302585092994046
Error: El valor debe ser mayor que 0: -5.0
Error: "hola" no es un número
  Causa original: java.lang.NumberFormatException: For input string: "hola"
```
