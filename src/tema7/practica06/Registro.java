package tema7.practica06;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Práctica 06.3: registro de mensajes con fecha y hora. */
public class Registro {

    private static final Path FICHERO = Path.of("src/tema7/ejemplos/registro.log");
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void anotar(String mensaje) {
        String linea = LocalDateTime.now().format(FORMATO) + " - " + mensaje + System.lineSeparator();
        try {
            // CREATE: lo crea si no existe. APPEND: añade al final
            Files.writeString(FICHERO, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("No se pudo escribir en el registro: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        anotar("Inicio del programa");
        anotar("Fin del programa");
        System.out.println("Consulta el fichero " + FICHERO);
    }
}
