# Tema 6: Tipos de datos avanzados. Solucionario

Soluciones de las prácticas de la UD6. Cada carpeta corresponde al enlace de su diapositiva (`src/tema6/practicaNN`) y tiene un `README.md` con las explicaciones.

| Práctica | Contenido | Clase con `main` | Necesita Gson |
|:---:|---|:---:|:---:|
| [01](practica01) | Genéricos, iteradores y comparadores | `App` | No |
| [02](practica02) | Colecciones: biblioteca | `Biblioteca` | No |
| [03](practica03) | Cadenas y expresiones regulares: validador | `App` | No |
| [04](practica04) | Lambdas y streams: ventas | `App` | No |
| [05](practica05) | JSON y XML: agenda | `App` | Sí |
| [06](practica06) | Gestión de un instituto (práctica final) | `App` | Sí |

Todas las clases están en el paquete `tema6.practicaNN`, dentro de la carpeta `src`.
Requiere Java 17 o superior.

## Añadir Gson al proyecto

Las prácticas 05 y 06 usan la librería Gson. Mientras no esté añadida, IntelliJ marcará errores en esas dos carpetas y **no compilará el proyecto**, tampoco para ejecutar los demás temas.

1. File → Project Structure → Libraries → + → From Maven.
2. Escribe la coordenada completa, con la versión: `com.google.code.gson:gson:2.15.0`. Pulsa OK.
3. Elige el módulo del proyecto y acepta.

Si no se puede descargar desde IntelliJ, baja el archivo [gson-2.15.0.jar](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.15.0/gson-2.15.0.jar) y añádelo con Libraries → + → Java.

La configuración de IntelliJ (`.idea` y `.iml`) no se sube al repositorio, así que cada persona que lo clone tiene que hacer este paso una vez.
