package tema7.practica01;

import java.io.File;

/** Práctica 01.4: muestra una carpeta en forma de árbol. */
public class ArbolCarpetas {

    public static void mostrar(File carpeta) {
        mostrar(carpeta, 0);
    }

    /** El parámetro nivel indica la profundidad: dos espacios por nivel. */
    private static void mostrar(File f, int nivel) {
        System.out.println("  ".repeat(nivel) + f.getName() + (f.isDirectory() ? "/" : ""));

        File[] contenido = f.listFiles();           // null si es un fichero: caso base
        if (contenido != null)
            for (File hijo : contenido)
                mostrar(hijo, nivel + 1);
    }

    public static void main(String[] args) {
        mostrar(new File("src"));
    }
}
