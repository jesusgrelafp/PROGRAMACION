package tema6.practica02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

/** Práctica 2: uso de Set, Map y Queue en una biblioteca. */
public class Biblioteca {

    /** Agrupa los libros por autor. */
    public static Map<String, List<Libro>> agruparPorAutor(Set<Libro> libros) {
        Map<String, List<Libro>> porAutor = new HashMap<>();
        for (Libro l : libros) {
            // si el autor todavía no está, empezamos con una lista vacía
            List<Libro> lista = porAutor.getOrDefault(l.getAutor(), new ArrayList<>());
            lista.add(l);
            porAutor.put(l.getAutor(), lista);
        }
        return porAutor;
    }

    public static void main(String[] args) {
        System.out.println("=== 2. HashSet: sin isbn repetidos ===");
        Set<Libro> libros = new HashSet<>();
        System.out.println(libros.add(new Libro("111", "Antología", "Rosalía de Castro", 1990)));
        System.out.println(libros.add(new Libro("222", "Follas novas", "Rosalía de Castro", 1880)));
        System.out.println(libros.add(new Libro("333", "Niebla", "Miguel de Unamuno", 1914)));
        System.out.println(libros.add(new Libro("444", "Antología", "Antonio Machado", 1995)));
        System.out.println(libros.add(new Libro("333", "Niebla (otra edición)", "Miguel de Unamuno", 1935)));
        System.out.println("Libros guardados: " + libros.size());

        System.out.println("\n=== 3. TreeSet: ordenados por título ===");
        Set<Libro> ordenados = new TreeSet<>(new LibroPorTituloComparator());
        ordenados.addAll(libros);
        for (Libro l : ordenados) System.out.println(l);

        System.out.println("\n=== 4. Map: libros por autor ===");
        for (Map.Entry<String, List<Libro>> par : agruparPorAutor(libros).entrySet()) {
            System.out.println(par.getKey() + ": " + par.getValue().size());
        }

        System.out.println("\n=== 5. Queue: reservas de Niebla ===");
        Queue<String> reservas = new LinkedList<>();
        reservas.offer("Ana");
        reservas.offer("Pepe");
        reservas.offer("Teo");
        while (!reservas.isEmpty()) {
            System.out.println("Se entrega a " + reservas.poll() + ". Esperan: " + reservas);
        }
    }
}
