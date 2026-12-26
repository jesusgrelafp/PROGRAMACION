package tema7.practica01;

import java.io.File;
import java.io.IOException;

/** Práctica 01.2: crea la carpeta UD7 con tres subcarpetas y un leeme.txt en cada una. */
public class CrearEstructura {

    public static void main(String[] args) {
        String[] subcarpetas = {"entrada", "salida", "copias"};

        for (String nombre : subcarpetas) {
            File carpeta = new File("UD7", nombre);
            // mkdirs() crea también UD7 si todavía no existe
            if (carpeta.mkdirs()) System.out.println("Creada la carpeta " + carpeta);
            else if (carpeta.isDirectory()) System.out.println("Ya existía la carpeta " + carpeta);
            else {
                System.out.println("No se pudo crear la carpeta " + carpeta);
                continue;                           // sin carpeta no hay fichero
            }

            File leeme = new File(carpeta, "leeme.txt");
            try {
                if (leeme.createNewFile()) System.out.println("  Creado " + leeme);
                else System.out.println("  Ya existía " + leeme);
            } catch (IOException e) {
                System.out.println("  Error al crear " + leeme + ": " + e.getMessage());
            }
        }
    }
}
