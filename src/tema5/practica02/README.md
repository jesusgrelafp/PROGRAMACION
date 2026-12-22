# Práctica 2: Sobrescritura, polimorfismo y casting

## Respuestas

**Apartado 2.** Aunque las tres variables son de tipo `Persona`, se ejecuta la versión de la clase real del objeto:

```
Persona: hola
Estudiante: hola
EstudianteInternacional: hola
```

Es **polimorfismo**: la versión de un método de instancia se decide en tiempo de ejecución según el objeto.

**Apartado 3.** Con los métodos `static` no ocurre lo mismo. Las tres llamadas muestran `metodoEstatico() de Persona`, porque se decide en tiempo de compilación según el **tipo de la variable**.
Un método `static` de la hija no sobrescribe al del padre, sino que lo **oculta**. Por eso no se debe usar `@Override` con ellos y lo correcto es llamarlos con el nombre de la clase (`Estudiante.metodoEstatico()`). IntelliJ avisa con un *warning* si se llaman a través de una variable.

**Apartado 4.** `(Estudiante) p4` compila porque `p4` es de tipo `Persona` y un `Estudiante` es una `Persona`. Pero el objeto real es un `Profesor`, así que al ejecutar salta:

```
java.lang.ClassCastException: class tema5.practica02.Profesor cannot be cast to class tema5.practica02.Estudiante
```

**Apartado 5.** `instanceof` comprueba el tipo real del objeto antes del casting, y así se evita la excepción. Desde Java 16 también se puede escribir `if (p instanceof Estudiante e) { ... }`.
