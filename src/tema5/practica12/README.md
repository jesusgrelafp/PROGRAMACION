# Práctica 12: Aserciones

Para activarlas en IntelliJ: Run → Edit Configurations → Modify options → Add VM options, y escribe `-ea`.
Desde la terminal: `java -ea tema5.practica12.RangoAssert`.

## Apartado 1: `RangoAssert`

| Entrada | Sin `-ea` | Con `-ea` |
|---|---|---|
| 7 | `Has introducido 7` | `Has introducido 7` |
| 15 | `Has introducido 15` (no se comprueba) | `Exception in thread "main" java.lang.AssertionError: Número fuera de rango: 15` |

## Apartado 2: `DiaSemana`
Con `-ea`, al llegar a `d = 8` el `default` lanza `AssertionError: Día no válido: 8`. Sin `-ea` muestra `8 -> desconocido`.
`assert false` sirve para marcar código que, si el programa es correcto, no debería ejecutarse nunca.

## Apartado 3: `Triangulo`
La aserción al final de `perimetro()` es una **postcondición**: comprueba que el resultado del método es correcto.
Con tres puntos iguales, el perímetro es 0 y con `-ea` salta el `AssertionError`.

## Apartado 4: `RangoExcepcion`
El apartado 1 no es un buen uso de `assert`, porque valida un **dato introducido por el usuario**.
Las aserciones vienen desactivadas por defecto, así que en un programa real esa comprobación desaparecería.
Además, `AssertionError` es un `Error`, no algo que se espere capturar.
Para validar entradas se usa una excepción, como `IllegalArgumentException`, que funciona siempre y se puede capturar.
