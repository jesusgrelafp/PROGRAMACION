package tema5.practica01;

/** Práctica 1: herencia y constructores. */
public class App {
    public static void main(String[] args) {
        // Apartado 3: todos heredan getNombre() de Persona
        System.out.println("=== Apartado 3: métodos heredados ===");
        Persona persona = new Persona("Ana", "Rúa Nova 1");
        Estudiante estudiante = new Estudiante("Luis", "Rúa do Vilar 2", "IES Rosalía", 1);
        EstudianteInternacional internacional = new EstudianteInternacional("Marie", "Rúa do Franco 3", "IES Rosalía", 1, "Francia");
        Profesor profesor = new Profesor("Xoán", "Praza de Galicia 4", "Programación");

        System.out.println(persona.getNombre());
        System.out.println(estudiante.getNombre());
        System.out.println(internacional.getNombre());
        System.out.println(profesor.getNombre());

        System.out.println("\nCadena de superclases de EstudianteInternacional:");
        Class<?> clase = internacional.getClass();
        while (clase != null) {
            System.out.println("  " + clase.getSimpleName());
            clase = clase.getSuperclass();
        }

        // Apartado 4: orden de ejecución de los constructores
        System.out.println("\n=== Apartado 4: orden de los constructores ===");
        new EstudianteInternacional();

        // Apartado 5: constructores con super(...) y atributos protected
        System.out.println("\n=== Apartado 5: constructores con parámetros ===");
        System.out.println(estudiante);
        System.out.println(internacional);
        System.out.println(profesor);
        System.out.println(new EstudianteInternacional("Kenji", "Japón"));
    }
}
