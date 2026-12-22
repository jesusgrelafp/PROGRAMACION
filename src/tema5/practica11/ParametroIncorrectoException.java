package tema5.practica11;

/**
 * Excepción propia verificada (checked): hereda de Exception,
 * así que el compilador obliga a capturarla o declararla.
 */
public class ParametroIncorrectoException extends Exception {

    public ParametroIncorrectoException(String mensaje) {
        super(mensaje);
    }

    /** Apartado 4: guarda la excepción original como causa. */
    public ParametroIncorrectoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
