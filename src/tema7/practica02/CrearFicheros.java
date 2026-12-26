package tema7.practica02;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/** Práctica 02.1: genera nombre(1).txt ... nombre(n).txt en una carpeta. */
public class CrearFicheros {

    public static void crear(File carpeta, String nombre, int n) throws IOException {
        if (!carpeta.isDirectory() && !carpeta.mkdirs())
            throw new IOException("No se pudo crear la carpeta " + carpeta);

        for (int i = 1; i <= n; i++) {
            String nombreFichero = nombre + "(" + i + ").txt";
            File fichero = new File(carpeta, nombreFichero);
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero))) {
                bw.write("Este es el fichero " + nombreFichero);
                bw.newLine();
            }
        }
    }

    public static void main(String[] args) {
        // Scanner de teclado: no se cierra, porque cerraría System.in
        Scanner teclado = new Scanner(System.in);
        System.out.print("Carpeta: ");
        String carpeta = teclado.nextLine();
        System.out.print("Nombre base: ");
        String nombre = teclado.nextLine();
        System.out.print("Número de ficheros: ");

        try {
            int n = Integer.parseInt(teclado.nextLine().trim());
            crear(new File(carpeta), nombre, n);
            System.out.println("Ficheros creados: " + n);
        } catch (NumberFormatException e) {
            System.out.println("Debes escribir un número entero");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
