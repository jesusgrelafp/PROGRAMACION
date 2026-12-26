package tema7.practica06;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

/** Práctica 06.1: líneas, palabras y caracteres de un fichero. */
public class Estadisticas {

    public static String analizar(Path ruta) throws IOException {
        List<String> lineas = Files.readAllLines(ruta);
        int palabras = 0, caracteres = 0;
        for (String linea : lineas) {
            caracteres += linea.length();               // sin contar los saltos de línea
            if (!linea.isBlank()) palabras += linea.trim().split("\\s+").length;
        }
        return lineas.size() + " líneas, " + palabras + " palabras, " + caracteres + " caracteres";
    }

    public static void main(String[] args) {
        try {
            System.out.println(analizar(Path.of("src/tema7/ejemplos/fichero.txt")));
        } catch (NoSuchFileException e) {
            System.out.println("No existe el fichero " + e.getFile());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
