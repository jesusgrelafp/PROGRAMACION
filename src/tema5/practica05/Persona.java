package tema5.practica05;

/**
 * Práctica 5: el modificador final.
 * Esta versión compila. Para cada apartado, descomenta la línea indicada
 * y observa el error que muestra IntelliJ (los mensajes están en el README).
 */
public /* final */ class Persona {      // Apartado 1: descomenta final
    protected String nombre;

    public Persona(String nombre) { this.nombre = nombre; }

    public /* final */ void miMetodo(String texto) {   // Apartado 3: descomenta final
        System.out.println("Persona: " + texto);
    }
}
