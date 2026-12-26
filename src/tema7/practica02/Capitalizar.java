package tema7.practica02;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/** Práctica 02.4: cada palabra del fichero empezará por mayúscula. */
public class Capitalizar {

    static String capitalizar(String linea) {
        StringBuilder sb = new StringBuilder();
        boolean inicioPalabra = true;
        for (char c : linea.toCharArray()) {
            sb.append(inicioPalabra ? Character.toUpperCase(c) : c);
            inicioPalabra = !Character.isLetterOrDigit(c);
        }
        return sb.toString();
    }

    public static void capitalizarFichero(String fichero) throws IOException {
        // 1. Leemos todo en memoria: no se puede leer y escribir a la vez el mismo fichero
        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) lineas.add(capitalizar(linea));
        }
        // 2. Con el fichero ya cerrado, lo volvemos a escribir
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }
        }
    }

    public static void main(String[] args) {
        try {
            capitalizarFichero("src/tema7/ejemplos/fichero.txt");
            System.out.println("Fichero modificado");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
