# Práctica 4: Clase Triángulo

Parte de las clases `Figura2D`, `Triangulo` y `Punto2D` de las diapositivas de clases abstractas. Se añaden:

- `perimetro()`, `esTriangulo()` y `tipoTriangulo()`.
- `toString()` con el área y el perímetro redondeados a 1 decimal.
- Un atributo `tipo`, que el constructor calcula al crear el triángulo.
- `toString()` en `Punto2D`, para imprimir los puntos como `[x=0.0, y=0.0]`.

Los lados son `double`, así que se comparan con un margen de tolerancia en lugar de con `==`. Por ejemplo, en el triángulo equilátero los lados salen 2.0 y 1.9999999999999998.

Salida del primer triángulo, la del enunciado:

```
El Triángulo es de tipo isósceles, de área 0.5 y perímetro 3.4
Sus puntos son: p1[x=0.0, y=0.0], p2[x=1.0, y=0.0], p3[x=0.0, y=1.0]
```
