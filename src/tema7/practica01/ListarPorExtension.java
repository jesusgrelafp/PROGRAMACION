package tema7.practica01;

import java.io.File;

/** Práctica 01.1: lista los ficheros de una carpeta según su extensión. */
public class ListarPorExtension {

    /** Lista los ficheros .txt de la carpeta. */
    public static void listar(File carpeta) {
        listar(carpeta, ".txt");
    }

    /** Sobrecarga: lista los ficheros con la extensión indicada ("java" o ".java"). */
    public static void listar(File carpeta, String extension) {
        File[] contenido = carpeta.listFiles();     // null si no es una carpeta
        if (contenido == null) {
            System.out.println("No es una carpeta accesible: " + carpeta);
            return;
        }
        String ext = extension.startsWith(".") ? extension : "." + extension;
        for (File f : contenido) {
            if (f.isFile() && f.getName().toLowerCase().endsWith(ext.toLowerCase()))
                System.out.println(f.getName());
        }
    }

    public static void main(String[] args) {
        File carpeta = new File("src/tema7/ejemplos");
        System.out.println("Ficheros .txt:");
        listar(carpeta);
        System.out.println("Ficheros .csv:");
        listar(carpeta, "csv");
    }
}
