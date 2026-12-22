package tema5.practica09;

import java.util.ArrayList;

/** Práctica 9: equals, hashCode y toString. */
public class App {
    public static void main(String[] args) {
        Libro l1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        Libro l2 = new Libro("Cien años de soledad", "Gabriel García Márquez", 2007); // otra edición
        Libro l3 = new Libro("Rayuela", "Julio Cortázar", 1963);

        System.out.println("l1: " + l1);
        System.out.println("l2: " + l2);
        System.out.println("l1 == l2       -> " + (l1 == l2));          // false: objetos distintos
        System.out.println("l1.equals(l2)  -> " + l1.equals(l2));       // true: mismo título y autor
        System.out.println("hashCode iguales -> " + (l1.hashCode() == l2.hashCode()));
        System.out.println("l1.equals(l3)  -> " + l1.equals(l3));

        ArrayList<Libro> biblioteca = new ArrayList<>();
        biblioteca.add(l3);
        biblioteca.add(l1);

        Libro buscado = new Libro("Cien años de soledad", "Gabriel García Márquez", 1990);
        System.out.println("\ncontains(buscado) -> " + biblioteca.contains(buscado));
        System.out.println("indexOf(buscado)  -> " + biblioteca.indexOf(buscado));
    }
}
