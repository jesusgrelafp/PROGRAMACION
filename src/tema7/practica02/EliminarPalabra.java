package tema7.practica02;

import java.io.*;
import java.util.regex.Pattern;

/** Práctica 02.3: elimina una palabra y guarda el resultado en fichero_2.txt. */
public class EliminarPalabra {

    /** datos/fichero.txt pasa a ser datos/fichero_2.txt */
    static File ficheroSalida(File entrada) {
        String nombre = entrada.getName();
        int punto = nombre.lastIndexOf('.');
        String nuevo = punto > 0
                ? nombre.substring(0, punto) + "_2" + nombre.substring(punto)
                : nombre + "_2";
        return new File(entrada.getParentFile(), nuevo);
    }

    public static File eliminar(File entrada, String palabra) throws IOException {
        // (?<!\p{L}) y (?!\p{L}): ni antes ni después puede haber otra letra.
        // Así, al borrar "casa" no se modifica "casado". Se quita también un espacio posterior.
        Pattern patron = Pattern.compile(
                "(?<!\\p{L})" + Pattern.quote(palabra) + "(?!\\p{L}) ?",
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

        File salida = ficheroSalida(entrada);
        try (BufferedReader br = new BufferedReader(new FileReader(entrada));
             BufferedWriter bw = new BufferedWriter(new FileWriter(salida))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                bw.write(patron.matcher(linea).replaceAll(""));
                bw.newLine();
            }
        }
        return salida;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Generado " + eliminar(new File("src/tema7/ejemplos/fichero.txt"), "casa"));
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
