package tema5.practica11;

/** Apartados 3 y 4: versión final con la excepción propia ParametroIncorrectoException. */
public class Logaritmo {

    /**
     * Calcula el logaritmo neperiano de un valor recibido como texto.
     * @param valor texto con el número
     * @return logaritmo neperiano del número
     * @throws ParametroIncorrectoException si el valor no es un número o es menor o igual que 0
     */
    public static double logaritmo(String valor) throws ParametroIncorrectoException {
        double x;
        try {
            x = Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            // apartado 4: se lanza la excepción propia guardando la original como causa
            throw new ParametroIncorrectoException("\"" + valor + "\" no es un número", e);
        }
        if (x <= 0) {
            throw new ParametroIncorrectoException("El valor debe ser mayor que 0: " + x);
        }
        return Math.log(x);
    }

    public static void main(String[] args) {
        String[] pruebas = (args.length > 0) ? args : new String[] {"10", "-5", "hola"};
        for (String p : pruebas) {
            try {
                System.out.println("ln(" + p + ") = " + logaritmo(p));
            } catch (ParametroIncorrectoException e) {
                System.out.println("Error: " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("  Causa original: " + e.getCause());
                }
            }
        }
    }
}
