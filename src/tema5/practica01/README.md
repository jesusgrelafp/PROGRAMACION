# Práctica 1: Herencia y constructores

Clases: `Persona`, `Estudiante`, `EstudianteInternacional`, `Profesor` y `App`.

## Respuestas

**Apartado 3.** Todos los objetos responden a `getNombre()` aunque solo está escrito en `Persona`: lo heredan.
La cadena de superclases de `EstudianteInternacional` es:

```
EstudianteInternacional
Estudiante
Persona
Object
```

`Object.getSuperclass()` devuelve `null`, por eso el bucle termina ahí.

**Apartado 4.** Al hacer `new EstudianteInternacional()` se muestra:

```
Constructor de Persona
Constructor de Estudiante
Constructor de EstudianteInternacional
```

Cada constructor empieza llamando (de forma implícita) a `super()`, así que primero se construye la parte del padre y después la de la hija.

**Apartado 5.** Con `super(nombre, direccion, ...)` cada hija delega en el constructor del padre la inicialización de los atributos heredados.
Al declarar los atributos de `Persona` como `protected`, las hijas también pueden asignarlos directamente (`this.nombre = nombre;`), como hace el tercer constructor de `EstudianteInternacional`.
