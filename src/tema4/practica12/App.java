package tema4.practica12;

import java.util.ArrayList;
import java.util.Random;

/** Práctica 11: prueba de Libro y Persona. */
public class App {

    public static void main(String[] args) {
        // Libro 1: probamos todos los métodos
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 3);
        libro1.pasarPagina();   // cerrado
        libro1.abrir();
        libro1.abrir();         // ya abierto
        libro1.pasarPagina();
        libro1.pasarPagina();
        libro1.pasarPagina();
        libro1.pasarPagina();   // ya en la última
        libro1.cerrar();
        libro1.cerrar();        // ya cerrado
        libro1.mostrarDatos();

        // Libro 2: llegamos a una página aleatoria
        Libro libro2 = new Libro("La Regenta", "Leopoldo Alas \"Clarín\"", 20);
        int destino = new Random().nextInt(libro2.getNumPaginas()) + 1;   // entre 1 y la última
        System.out.println("\nVamos a la página " + destino);
        libro2.abrir();
        while (libro2.getPaginaActual() < destino) {
            libro2.pasarPagina();
        }
        libro2.mostrarDatos();

        // Personas
        System.out.println();
        Persona ana = new Persona("Ana", 19);
        Persona luis = new Persona("Luis", 22);
        ana.hablar(luis);

        // --- ArrayList<Libro>: los guardamos todos y buscamos uno por título ---
        ArrayList<Libro> libros = new ArrayList<>();
        libros.add(libro1);
        libros.add(libro2);
        libros.add(new Libro("Cien años de soledad", "Gabriel García Márquez", 15));

        System.out.println("\nTodos los libros de la biblioteca:");
        for (Libro l : libros) {
            l.mostrarDatos();
        }

        String tituloBuscado = "La Regenta";
        Libro encontrado = null;
        for (Libro l : libros) {
            if (l.getTitulo().equalsIgnoreCase(tituloBuscado)) {
                encontrado = l;
            }
        }
        if (encontrado != null) {
            System.out.println("\nEncontrado '" + tituloBuscado + "':");
            encontrado.mostrarDatos();
        } else {
            System.out.println("\nNo se ha encontrado el libro '" + tituloBuscado + "'");
        }
    }
}
