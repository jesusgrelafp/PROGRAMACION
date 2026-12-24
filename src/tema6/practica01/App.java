package tema6.practica01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Práctica 1: genéricos, iteradores y comparadores. */
public class App {

    /** Cuenta cuántas veces aparece el elemento en la lista. */
    public static <T> int contar(List<T> lista, T elemento) {
        int total = 0;
        for (T e : lista) {
            if (e.equals(elemento)) total++;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Clase genérica Par ===");
        Par<String, Integer> edad = new Par<>("Pepe", 20);
        Par<Integer, String> dia = new Par<>(1, "Lunes");
        System.out.println(edad);
        System.out.println(dia);

        System.out.println("\n=== 2. Método genérico contar ===");
        System.out.println("Veces que aparece 5: " + contar(List.of(5, 3, 5, 8, 5), 5));
        System.out.println("Veces que aparece Ana: " + contar(List.of("Ana", "Pepe", "Ana"), "Ana"));

        Alumno pepe = new Alumno("Pepe", "44444444A", 20);
        Alumno teo = new Alumno("Teo", "11111111H", 17);
        Alumno juan = new Alumno("Juan", "33333333P", 25);
        Alumno juan2 = new Alumno("Juan", "55555555K", 19);
        Alumno ada = new Alumno("Ada", "22222222J", 18);

        System.out.println("\n=== 3. Orden natural: por DNI (Comparable) ===");
        List<Alumno> lista = new ArrayList<>(List.of(pepe, teo, juan, juan2, ada));
        Collections.sort(lista);
        lista.forEach(a -> System.out.println(a));

        System.out.println("\n=== 4. Recorrer un Grupo y eliminar menores (Iterable e Iterator) ===");
        Grupo grupo = new Grupo("1º DAW");
        grupo.agregar(pepe);
        grupo.agregar(teo);
        grupo.agregar(juan);
        grupo.agregar(ada);
        for (Alumno a : grupo) System.out.println(a);
        grupo.eliminarMenores();

        System.out.println("Después de eliminar a los menores:");
        for (Alumno a : grupo) System.out.println(a);

        System.out.println("\n=== 5. Por nombre y edad (Comparator) ===");
        Collections.sort(lista, new AlumnoPorNombreComparator());
        lista.forEach(a -> System.out.println(a));
    }
}
