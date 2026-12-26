package tema7.practica03;

import java.io.*;

/** Práctica 03.1: cifrado César de un fichero de texto. */
public class Cesar {

    /** Desplaza solo las letras de la A a la Z; tildes, ñ y signos quedan igual. */
    static char desplazar(char c, int n) {
        char base;
        if (c >= 'a' && c <= 'z') base = 'a';
        else if (c >= 'A' && c <= 'Z') base = 'A';
        else return c;
        // floorMod da siempre un resultado de 0 a 25, también con números negativos (% no)
        return (char) (base + Math.floorMod(c - base + n, 26));
    }

    public static void cifrar(String entrada, String salida, int n) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(entrada));
             BufferedWriter bw = new BufferedWriter(new FileWriter(salida))) {
            int c;
            while ((c = br.read()) != -1)
                bw.write(desplazar((char) c, n));
        }
    }

    /** Descifrar es cifrar con el desplazamiento contrario. */
    public static void descifrar(String entrada, String salida, int n) throws IOException {
        cifrar(entrada, salida, -n);
    }

    public static void main(String[] args) {
        try {
            cifrar("src/tema7/ejemplos/fichero.txt", "src/tema7/ejemplos/cifrado.txt", 2);
            descifrar("src/tema7/ejemplos/cifrado.txt", "src/tema7/ejemplos/descifrado.txt", 2);
            System.out.println("Compara fichero.txt y descifrado.txt: deben ser iguales");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
