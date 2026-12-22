# Práctica 8: Depurar una jerarquía

Esta práctica se resuelve en IntelliJ con el debugger, no programando. El código de esta carpeta sirve para seguir los pasos.
Los comentarios `// breakpoint` indican dónde poner los puntos de ruptura. Lanza la depuración con **Debug** (Mayús + F9).

## Apartado 1: tipo real y mensaje en cada vuelta

| Vuelta | Variable `a` en el panel Variables | Mensaje mostrado |
|---|---|---|
| 1 | `a = {Animal@…}` | El animal hace un ruido |
| 2 | `a = {Perro@…}` | El perro ladra |
| 3 | `a = {Pitbull@…}` | El pitbull tiene un ladrido profundo |

La variable siempre es de tipo `Animal`, pero el panel muestra la clase real del objeto.

## Apartado 2: Step Into (F7) sobre `a.hacerRuido()`

En cada vuelta, IntelliJ entra en una versión distinta del método: `Animal.hacerRuido()`, luego `Perro.hacerRuido()` y luego `Pitbull.hacerRuido()`.
Es el polimorfismo: la versión se decide en ejecución según el objeto, no según el tipo de la variable.
Con **Evaluate Expression** (Alt + F8) se puede comprobar, por ejemplo, `a instanceof Perro`: da `false`, `true` y `true`.

## Apartado 3: orden de los constructores

Con breakpoints en los tres constructores y F9 (Resume) para saltar de uno a otro, el orden en que se **paran** es:

1. `Persona(...)`
2. `Estudiante(...)`
3. `EstudianteInternacional(...)`

Si en vez de breakpoints usas F7 sobre `new EstudianteInternacional(...)`, verás que **se entra** primero en el constructor de la hija, pero su primera instrucción, `super(...)`, salta al de `Estudiante` y este al de `Persona`.
Por eso el cuerpo de `Persona` es el primero que **termina de ejecutarse**. Con Mayús + F8 (Step Out) vuelves a la clase hija.

## Apartado 4: atributos heredados

Al desplegar `e` en el panel Variables aparecen todos sus atributos juntos:

| Atributo | Declarado en |
|---|---|
| `nombre`, `direccion` | `Persona` |
| `centro`, `curso` | `Estudiante` |
| `pais` | `EstudianteInternacional` |

El objeto es uno solo y contiene los atributos de toda la jerarquía.
