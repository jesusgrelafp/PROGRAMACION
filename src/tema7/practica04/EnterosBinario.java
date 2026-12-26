package tema7.practica04;

import java.io.*;
import java.util.Random;

/** Práctica 04.1: guarda n enteros aleatorios y calcula máximo, mínimo y media. */
public class EnterosBinario {

    public static void generar(String fichero, int n) throws IOException {
        Random azar = new Random();
        try (DataOutputStream out = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(fichero)))) {
            for (int i = 0; i < n; i++)
                out.writeInt(azar.nextInt(1000) + 1);       // de 1 a 1000
        }
    }

    public static void mostrarEstadisticas(String fichero) throws IOException {
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE, cantidad = 0;
        long suma = 0;

        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(fichero)))) {
            while (true) {
                int num = in.readInt();
                max = Math.max(max, num);
                min = Math.min(min, num);
                suma += num;
                cantidad++;
            }
        } catch (EOFException e) {
            // Fin de fichero: es la salida normal del bucle
        }

        if (cantidad == 0) System.out.println("El fichero está vacío");
        else System.out.printf("Máximo: %d, mínimo: %d, media: %.2f%n",
                               max, min, (double) suma / cantidad);
    }

    public static void main(String[] args) {
        try {
            generar("src/tema7/ejemplos/enteros.dat", 50);
            mostrarEstadisticas("src/tema7/ejemplos/enteros.dat");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
