# Práctica 9: Libros (equals, hashCode y toString)

Resultados del `main`:

| Expresión | Resultado | Por qué |
|---|---|---|
| `l1 == l2` | `false` | `==` compara referencias: son dos objetos distintos |
| `l1.equals(l2)` | `true` | mismo título y autor (el año no cuenta) |
| `l1.hashCode() == l2.hashCode()` | `true` | `hashCode()` usa los mismos atributos que `equals()` |
| `biblioteca.contains(buscado)` | `true` | `contains()` usa `equals()` |
| `biblioteca.indexOf(buscado)` | `1` | posición del primer libro igual |

Si quitas `equals()`, se usa el de `Object`, que compara referencias. Entonces `contains()` devuelve `false` e `indexOf()` devuelve `-1`.
