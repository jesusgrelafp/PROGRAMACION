# Práctica 5: El modificador `final` en la herencia

El código de esta carpeta compila tal cual. Para cada apartado, descomenta lo indicado en los comentarios y compila.
Estos son los errores que da el compilador (IntelliJ los subraya en rojo con el mismo mensaje):

## Apartado 1: clase `Persona` declarada `final`

```
Estudiante.java:3: error: cannot inherit from final Persona
Profesor.java:3: error: cannot inherit from final Persona
```

Una clase `final` no puede tener clases hijas, así que ni `Estudiante` ni `Profesor` compilan.

## Apartado 2: `class MiTexto extends String`

```
MiTexto.java: error: cannot inherit from final String
```

En el Javadoc, `String` aparece declarada como `public final class String`. Es `final` para que nadie pueda cambiar su comportamiento: los `String` son inmutables y se usan en toda la API de Java.

## Apartado 3: `miMetodo()` declarado `final` en `Persona`

```
Profesor.java:7: error: miMetodo(String) in Profesor cannot override miMetodo(String) in Persona
  overridden method is final
```

Un método `final` se hereda y se puede usar desde las hijas, pero no se puede sobrescribir.
