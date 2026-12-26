package tema7.practica06;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Stream;

/** Práctica 06.2: copia los .txt de una carpeta a la subcarpeta copias. */
public class CopiaSeguridad {

    /** Devuelve el número de ficheros copiados. */
    public static int copiar(Path carpeta) throws IOException {
        Path destino = carpeta.resolve("copias");       // carpeta/copias
        Files.createDirectories(destino);

        List<Path> textos;
        try (Stream<Path> rutas = Files.list(carpeta)) {
            textos = rutas.filter(Files::isRegularFile)
                          .filter(p -> p.toString().toLowerCase().endsWith(".txt"))
                          .toList();
        }
        // for en vez de forEach: Files.copy lanza IOException y en una lambda
        // habría que capturarla dentro
        for (Path p : textos)
            Files.copy(p, destino.resolve(p.getFileName()), StandardCopyOption.REPLACE_EXISTING);
        return textos.size();
    }

    public static void main(String[] args) {
        try {
            System.out.println("Ficheros copiados: " + copiar(Path.of("src/tema7/ejemplos")));
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
