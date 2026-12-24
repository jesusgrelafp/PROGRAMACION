# Práctica 4: Análisis de ventas

| Apartado | Operaciones |
|:---:|---|
| 1 | `removeIf` y `forEach`, directamente sobre la lista |
| 2 | `filter` → `sorted` → `collect` |
| 3 | `map` → `distinct` → `sorted` → `joining` |
| 4 | `map` → `reduce` |
| 5 | `groupingBy` |

- `removeIf` **sí modifica** la lista original; los streams no.
- En `reduce(0.0, (a, b) -> a + b)`, `0.0` es el valor inicial y `a` acumula el resultado.

Otra forma de ordenar por precio en el apartado 2:

```java
.sorted(Comparator.comparing(Venta::getPrecio))
```

El orden de las categorías puede variar, porque `groupingBy` usa un `HashMap`.
