package tema5.practica11;

/**
 * Apartados 1 y 2: versión con IllegalArgumentException (no verificada).
 * Compila sin try-catch ni throws, porque hereda de RuntimeException.
 */
public class LogaritmoRuntime {

    public static double logaritmo(String valor) {
        double x = Double.parseDouble(valor);
        if (x <= 0) {
            throw new IllegalArgumentException("El valor debe ser mayor que 0: " + x);
        }
        return Math.log(x);
    }

    public static void main(String[] args) {
        System.out.println(logaritmo("10"));
        System.out.println(logaritmo("-5"));   // el programa termina con la excepción
    }
}
