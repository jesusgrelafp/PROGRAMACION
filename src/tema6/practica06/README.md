# Práctica 6: Gestión de un instituto (práctica final)

**Antes de empezar:** añade Gson al proyecto (ver el [README del tema](../README.md)).

| Apartado | Qué se usa |
|:---:|---|
| 1 | JAR con la clase `Validador` |
| 2 | Gson, `filter` y expresiones regulares |
| 3 | `HashMap<String, Alumno>` con el dni como clave |
| 4 | Streams: `average`, `filter`, `sorted` y `joining` |
| 5 | DOM (`newDocument()`) y `Transformer` |

## Apartado 1: crear y usar el JAR

En este repositorio `Validador` ya está en `tema6.practica03`, así que `App` compila sin el JAR. Para hacer el ejercicio completo, crea un proyecto nuevo con las clases de esta carpeta y usa el JAR.

**Con IntelliJ**

1. File → Project Structure → Artifacts → + → JAR → From modules with dependencies.
2. Build → Build Artifacts → Build. El JAR aparece en `out/artifacts`.
3. En el proyecto nuevo: File → Project Structure → Libraries → + → Java, y selecciona el JAR.

**Con la terminal**, desde la carpeta raíz del repositorio:

```
javac -encoding UTF-8 -d out/validador src/tema6/practica03/Validador.java
jar --create --file validador.jar -C out/validador .
```

El `import` es el mismo en los dos casos: `import tema6.practica03.Validador;`

## Resultado esperado

- Se leen 5 alumnos y se descarta a Teo, porque su DNI (`1234A`) no es válido.
- Aprobados, de mayor a menor nota: Ada, Ana y Juan.
