package tema7.practica04;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

/**
 * Práctica 04.4: almacén de productos con acceso aleatorio.
 * Registro: código int (4) + unidades int (4) + precio double (8) = 16 bytes.
 */
public class Almacen {

    private static final int TAM_REGISTRO = 16;
    private static final int POS_PRECIO = 8;        // el precio va tras los dos int

    private final String fichero;

    public Almacen(String fichero) {
        this.fichero = fichero;
    }

    public void anadir(int codigo, int unidades, double precio) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(fichero, "rw")) {
            raf.seek(raf.length());                 // al final del fichero
            raf.writeInt(codigo);
            raf.writeInt(unidades);
            raf.writeDouble(precio);
        }
    }

    public int cantidad() throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(fichero, "rw")) {
            return (int) (raf.length() / TAM_REGISTRO);
        }
    }

    public String consultar(int pos) throws IOException {
        comprobar(pos);
        try (RandomAccessFile raf = new RandomAccessFile(fichero, "r")) {
            raf.seek((long) pos * TAM_REGISTRO);
            return String.format("[%d] código %d, %d unidades, %.2f €",
                    pos, raf.readInt(), raf.readInt(), raf.readDouble());
        }
    }

    /** Solo se escriben los 8 bytes del precio: el resto del fichero no se toca. */
    public void modificarPrecio(int pos, double precio) throws IOException {
        comprobar(pos);
        try (RandomAccessFile raf = new RandomAccessFile(fichero, "rw")) {
            raf.seek((long) pos * TAM_REGISTRO + POS_PRECIO);
            raf.writeDouble(precio);
        }
    }

    private void comprobar(int pos) throws IOException {
        if (pos < 0 || pos >= cantidad())
            throw new IllegalArgumentException("No existe la posición " + pos);
    }

    // ---------- Menú ----------
    private static final Scanner teclado = new Scanner(System.in);

    private static String pedir(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim().replace(',', '.');     // admite 2,50 y 2.50
    }

    public static void main(String[] args) {
        Almacen almacen = new Almacen("src/tema7/ejemplos/almacen.dat");
        String opcion;
        do {
            System.out.println("\n1. Añadir  2. Consultar  3. Modificar precio  4. Listar  0. Salir");
            opcion = pedir("Opción: ");
            try {
                switch (opcion) {
                    case "1" -> almacen.anadir(Integer.parseInt(pedir("Código: ")),
                                               Integer.parseInt(pedir("Unidades: ")),
                                               Double.parseDouble(pedir("Precio: ")));
                    case "2" -> System.out.println(
                                almacen.consultar(Integer.parseInt(pedir("Posición: "))));
                    case "3" -> almacen.modificarPrecio(Integer.parseInt(pedir("Posición: ")),
                                                        Double.parseDouble(pedir("Nuevo precio: ")));
                    case "4" -> {
                        for (int i = 0; i < almacen.cantidad(); i++)
                            System.out.println(almacen.consultar(i));
                    }
                    case "0" -> System.out.println("Hasta luego");
                    default -> System.out.println("Opción no válida");
                }
            } catch (NumberFormatException e) {     // antes que IllegalArgumentException
                System.out.println("Debes escribir un número");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (IOException e) {
                System.out.println("Error de E/S: " + e.getMessage());
            }
        } while (!opcion.equals("0"));
    }
}
