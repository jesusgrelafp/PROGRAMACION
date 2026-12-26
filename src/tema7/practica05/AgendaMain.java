package tema7.practica05;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/** Práctica 05.4: menú de la agenda. Se carga al empezar y se guarda al salir. */
public class AgendaMain {

    private static final String CARPETA = "src/tema7/ejemplos/";
    private static final String FICHERO = CARPETA + "agenda.dat";
    private static final Scanner teclado = new Scanner(System.in);

    private static String pedir(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    private static void mostrar(List<Contacto> lista) {
        if (lista.isEmpty()) System.out.println("No hay contactos");
        for (Contacto c : lista) System.out.println(c);
    }

    public static void main(String[] args) {
        Agenda agenda;
        try {
            agenda = Agenda.cargar(FICHERO);
        } catch (IOException e) {
            // Salimos: si continuáramos con una agenda vacía, al guardar perderíamos los datos
            System.out.println("No se pudo leer " + FICHERO + ": " + e.getMessage());
            return;
        }

        String opcion;
        do {
            System.out.println("\n1. Añadir  2. Buscar  3. Eliminar  4. Listar  "
                             + "5. Exportar CSV  6. Importar CSV  0. Salir");
            opcion = pedir("Opción: ");
            try {
                switch (opcion) {
                    case "1" -> {
                        Contacto c = new Contacto(pedir("Nombre: "), pedir("Teléfono: "), pedir("Correo: "));
                        System.out.println(agenda.anadir(c) ? "Añadido" : "Ya existe ese correo");
                    }
                    case "2" -> mostrar(agenda.buscar(pedir("Nombre: ")));
                    case "3" -> System.out.println(
                                agenda.eliminar(pedir("Correo: ")) ? "Eliminado" : "No existe");
                    case "4" -> mostrar(agenda.listar());
                    case "5" -> agenda.exportarCsv(CARPETA + pedir("Fichero: "));
                    case "6" -> System.out.println(
                                agenda.importarCsv(CARPETA + pedir("Fichero: ")) + " contactos añadidos");
                    case "0" -> {
                        agenda.guardar(FICHERO);
                        System.out.println("Agenda guardada");
                    }
                    default -> System.out.println("Opción no válida");
                }
            } catch (IOException e) {
                System.out.println("Error de E/S: " + e.getMessage());
            }
        } while (!opcion.equals("0"));
    }
}
