# Práctica 2: Biblioteca

| Apartado | Colección | Motivo |
|:---:|---|---|
| 2 | `HashSet<Libro>` | No admite repetidos |
| 3 | `TreeSet<Libro>` | Mantiene los libros ordenados |
| 4 | `HashMap<String, List<Libro>>` | Se busca por autor, y cada autor tiene varios libros |
| 5 | `Queue<String>` (`LinkedList`) | El primero que llega es el primero que sale |

## ¿Qué devuelve `add()` con un isbn repetido?

Devuelve `false` y no añade el libro. `HashSet` compara primero `hashCode()` y, si coincide, `equals()`. Como los dos se basan en el isbn, considera que es el mismo libro aunque cambie el título.

## ¿Por qué el comparador mira también el isbn?

`TreeSet` no usa `equals()`: si el comparador devuelve 0, el elemento está repetido. Hay dos libros titulados *Antología*; si solo se comparase el título, el segundo se perdería.

El orden en que se muestran los autores puede variar, porque `HashMap` no garantiza ningún orden.
