package tema7.practica03;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Prácticas 03.2 y 03.3: combina ficheros palabra a palabra. */
public class CombinarFicheros {

    /** Combina dos ficheros tomando una palabra de cada uno. */
    public static void combinar(File a, File b, File salida) throws IOException {
        combinar(List.of(a, b), salida);            // reutilizamos la versión general
    }

    /** Sobrecarga: combina todos los ficheros de la lista. */
    public static void combinar(List<File> ficheros, File salida) throws IOException {
        List<Scanner> lectores = new ArrayList<>();
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(salida)))) {
            for (File f : ficheros) lectores.add(new Scanner(f));

            boolean quedan = true;
            while (quedan) {
                quedan = false;
                for (Scanner sc : lectores) {       // una ronda: una palabra de cada uno
                    if (sc.hasNext()) {
                        pw.print(sc.next() + " ");
                        quedan = true;
                    }
                }
            }
        } finally {
            // Número variable de recursos: no caben en el try, se cierran aquí
            for (Scanner sc : lectores) sc.close();
        }
    }

    public static void main(String[] args) {
        try {
            combinar(new File("src/tema7/ejemplos/a.txt"), new File("src/tema7/ejemplos/b.txt"),
                     new File("src/tema7/ejemplos/combinado.txt"));
            combinar(List.of(new File("src/tema7/ejemplos/a.txt"),
                             new File("src/tema7/ejemplos/b.txt"),
                             new File("src/tema7/ejemplos/c.txt")),
                     new File("src/tema7/ejemplos/combinado3.txt"));
            System.out.println("Ficheros combinados");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
