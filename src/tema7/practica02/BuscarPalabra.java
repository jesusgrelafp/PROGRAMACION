package tema7.practica02;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/** Práctica 02.2: cuenta las apariciones de una palabra en un fichero. */
public class BuscarPalabra {

    /** Cuenta palabras completas, sin distinguir mayúsculas y minúsculas. */
    public static int contar(String fichero, String palabra) throws IOException {
        int veces = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Separamos por todo lo que no sea letra (\p{L}) ni número (\p{N}),
                // así "casa," y "(casa)" también cuentan
                for (String p : linea.split("[^\\p{L}\\p{N}]+"))
                    if (p.equalsIgnoreCase(palabra)) veces++;
            }
        }
        return veces;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Apariciones: " + contar("src/tema7/ejemplos/fichero.txt", "casa"));
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}
