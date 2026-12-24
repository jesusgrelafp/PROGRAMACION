# Práctica 1: Genéricos, iteradores y comparadores

- **`Par<K, V>`**: `K` y `V` se sustituyen por tipos concretos al crear el objeto, por ejemplo `Par<String, Integer>`.
- **`contar(List<T>, T)`**: el `<T>` va antes del tipo de retorno. Se compara con `equals()`, no con `==`, porque son objetos.
- **`Alumno`** implementa `Comparable`: su orden natural es por DNI y lo usa `Collections.sort(lista)`. El DNI es un buen orden natural porque no se repite; con la edad o el nombre habría empates.
- **`Grupo`** implementa `Iterable`: por eso funciona `for (Alumno a : grupo)`. Aprovecha el iterador del `ArrayList`.
- **`AlumnoPorNombreComparator`**: un orden distinto sin tocar la clase `Alumno`. Hay dos alumnos llamados Juan, así que desempata por edad.

## ¿Por qué no se elimina dentro de un for-each?

Al modificar la lista mientras se recorre, Java lanza una `ConcurrentModificationException`. El método `remove()` del iterador elimina el último elemento devuelto por `next()` sin romper el recorrido.
