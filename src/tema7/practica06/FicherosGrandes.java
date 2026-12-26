package tema7.practica06;

import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/** Práctica 06.4: los 5 ficheros más grandes de una carpeta y sus subcarpetas. */
public class FicherosGrandes {

    /** Files.size() lanza IOException: la capturamos aquí para poder usarla en una lambda. */
    static long tamano(Path p) {
        try {
            return Files.size(p);
        } catch (IOException e) {
            return 0;
        }
    }

    public static List<Path> mayores(Path carpeta, int n) throws IOException {
        try (Stream<Path> rutas = Files.walk(carpeta)) {
            return rutas.filter(Files::isRegularFile)
                        .sorted(Comparator.comparingLong(FicherosGrandes::tamano).reversed())
                        .limit(n)
                        .toList();
        }
    }

    public static void main(String[] args) {
        try {
            for (Path p : mayores(Path.of("."), 5))
                System.out.printf("%,12d bytes  %s%n", tamano(p), p);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
