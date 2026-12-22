package tema5.practica10;

/**
 * Práctica 10: logaritmo neperiano del número recibido como argumento.
 * En IntelliJ: Run → Edit Configurations → Program arguments.
 */
public class Logaritmo {
    public static void main(String[] args) {
        try {
            double x = Double.parseDouble(args[0]);
            System.out.println("ln(" + x + ") = " + Math.log(x));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: falta el argumento. Uso: java Logaritmo <número>");
        } catch (NumberFormatException e) {
            System.out.println("Error: \"" + args[0] + "\" no es un número");
        } finally {
            System.out.println("Fin del programa");
        }
    }
}
