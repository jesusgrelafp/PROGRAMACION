package tema7.practica01;

import java.io.File;

/** Práctica 01.3: tamaño total de una carpeta y sus subcarpetas (recursivo). */
public class TamanoCarpeta {

    public static long tamano(File f) {
        if (f.isFile()) return f.length();          // caso base

        long total = 0;
        File[] contenido = f.listFiles();
        if (contenido != null) {                    // null: no existe o sin permiso
            for (File hijo : contenido)
                total += tamano(hijo);              // caso general
        }
        return total;
    }

    public static void main(String[] args) {
        File carpeta = new File(".");
        System.out.println(carpeta.getAbsolutePath() + ": " + tamano(carpeta) + " bytes");
    }
}
