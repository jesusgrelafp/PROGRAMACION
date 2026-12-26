# UD7 - Entrada/Salida e Interfaz gráfica: soluciones

Copia la carpeta `tema7` completa dentro de `src`, junto a `tema6`.

```
src/tema7/
├── README.md
├── ejemplos/                     ficheros de prueba y ficheros que generan los programas
├── practica01 … practica08/      clases Java normales
├── practica09/                   proyecto Maven (JavaFX)
└── practica10/                   proyecto Maven (JavaFX)
```

## Paso obligatorio: excluir practica09 y practica10

Son proyectos Maven con JavaFX. IntelliJ no debe compilarlos con el resto de `src`, porque el proyecto principal
no tiene JavaFX y **daría errores en todas las prácticas**. Solo hay que hacerlo una vez:

1. En el panel Project, selecciona `practica09` y `practica10` (Ctrl + clic).
2. Clic derecho > **Mark Directory as** > **Excluded**. Las carpetas se verán en naranja.

La exclusión se guarda en el fichero `.iml` del proyecto. Si lo subes a GitHub, quien clone el repositorio ya
la tendrá hecha.

## Prácticas 01 a 08

| Práctica | Clases que se ejecutan |
|---|---|
| 01 Clase File | ListarPorExtension, CrearEstructura, TamanoCarpeta, ArbolCarpetas |
| 02 Ficheros de texto | CrearFicheros, BuscarPalabra, EliminarPalabra, Capitalizar |
| 03 Ficheros de texto | Cesar, CombinarFicheros, Aprobados |
| 04 Ficheros binarios | EnterosBinario, CompararFormatos, CopiarImagen, Almacen |
| 05 Serialización | AgendaMain |
| 06 java.nio | Estadisticas, CopiaSeguridad, Registro, FicherosGrandes |
| 07 Componentes Swing | Calculadora, Conversor, Registro, FichaAlumno |
| 08 Aplicaciones Swing | TresEnRaya, Cronometro, Mecanografia |

Requieren JDK 21 o posterior, sin bibliotecas. Leen y escriben en `src/tema7/ejemplos`. La ruta es relativa a la
raíz del proyecto, que es la carpeta de trabajo por defecto en IntelliJ.

**FichaAlumno** necesita el plugin **Swing UI Designer** y compilarse desde IntelliJ: el IDE genera la ventana a
partir de `FichaAlumno.form`. Con `javac` compila, pero falla al ejecutar.

## Prácticas 09 y 10 (JavaFX)

| Práctica | Aplicaciones |
|---|---|
| 09 JavaFX | ContadorApp, ListaCompra, BotonEscurridizo, TresEnRayaApp, ReservaApp |
| 10 Proyecto final | ContactosApp |

Abre cada una como proyecto independiente: File > Open y elige su `pom.xml`.

- Desde IntelliJ: panel Maven > Plugins > javafx > `javafx:run`. Para cambiar de aplicación, modifica
  `main.class` en el `pom.xml`.
- Desde un terminal, en la carpeta de la práctica: `mvn javafx:run`. Para otra aplicación:
  `mvn javafx:run -Dmain.class=tema7.practica09.reserva.ReservaApp`

Usan JavaFX 27, que necesita JDK 25 o posterior. Con JDK 21, cambia en cada `pom.xml` las dos propiedades que se
indican en el comentario.
