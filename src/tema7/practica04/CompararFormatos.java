package tema7.practica04;

import java.io.*;
import java.util.Random;

/** Práctica 04.2: mismos datos en texto y en binario, tamaño y tiempo. */
public class CompararFormatos {

    static void escribirTexto(int[] datos, File f) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(f)))) {
            for (int n : datos) pw.println(n);
        }
    }

    static void escribirBinario(int[] datos, File f) throws IOException {
        try (DataOutputStream out = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(f)))) {
            for (int n : datos) out.writeInt(n);
        }
    }

    public static void main(String[] args) {
        // Usamos todo el rango de int; con números de 1 a 1000 el de texto
        // podría ocupar parecido, porque cada número tendría pocas cifras
        int[] datos = new Random().ints(100_000).toArray();
        File texto = new File("src/tema7/ejemplos/numeros.txt");
        File binario = new File("src/tema7/ejemplos/numeros.dat");

        try {
            long inicio = System.nanoTime();
            escribirTexto(datos, texto);
            long tiempoTexto = System.nanoTime() - inicio;

            inicio = System.nanoTime();
            escribirBinario(datos, binario);
            long tiempoBinario = System.nanoTime() - inicio;

            System.out.printf("Texto:   %,10d bytes  %.2f ms%n", texto.length(), tiempoTexto / 1e6);
            System.out.printf("Binario: %,10d bytes  %.2f ms%n", binario.length(), tiempoBinario / 1e6);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
