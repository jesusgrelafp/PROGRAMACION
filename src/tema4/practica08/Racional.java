package tema4.practica08;

/**
 * Práctica 11: número racional (una fracción numerador/denominador), con
 * métodos estáticos.
 * <p>
 * Cada Racional se simplifica automáticamente en el constructor (se divide
 * por el máximo común divisor) y siempre guarda el signo en el numerador,
 * de forma que dos fracciones equivalentes como 2/4 y 1/2 se representan
 * internamente igual.
 * <p>
 * Todas las operaciones (sumar, restar, multiplicar, dividir) devuelven un
 * Racional nuevo ya simplificado; la clase no modifica nunca los operandos
 * originales.
 */
public class Racional {

    /** Atributo de clase: número total de objetos Racional creados hasta ahora. */
    private static int cantidadRacionales = 0;

    private int numerador;
    private int denominador;

    /**
     * Crea un racional a partir de un numerador y un denominador, y lo deja
     * simplificado.
     * <p>
     * Si el denominador es 0, se avisa por pantalla y se usa 1 en su lugar
     * (para no dividir entre 0). Si el denominador es negativo, el signo se
     * traslada al numerador, de modo que el denominador final siempre es
     * positivo.
     *
     * @param numerador   numerador de la fracción
     * @param denominador denominador de la fracción (no debería ser 0)
     */
    public Racional(int numerador, int denominador) {
        if (denominador == 0) {
            System.out.println("El denominador no puede ser 0. Se usa 1.");
            denominador = 1;
        }
        // El signo siempre en el numerador
        if (denominador < 0) {
            numerador = -numerador;
            denominador = -denominador;
        }
        int m = mcd(numerador, denominador);
        this.numerador = numerador / m;
        this.denominador = denominador / m;
        cantidadRacionales++;
    }

    /**
     * Calcula el máximo común divisor de dos números mediante el algoritmo
     * de Euclides.
     *
     * @param a primer número (puede ser negativo o 0)
     * @param b segundo número (puede ser negativo o 0)
     * @return el máximo común divisor de a y b; si ambos son
     *         0, devuelve 1 (para evitar una división por 0 al simplificar)
     */
    public static int mcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a == 0 ? 1 : a;
    }

    /**
     * Devuelve cuántos objetos Racional se han creado en total durante la
     * ejecución del programa.
     *
     * @return el número de Racionales creados hasta ahora
     */
    public static int getCantidadRacionales() {
        return cantidadRacionales;
    }

    /** @return el numerador, ya simplificado */
    public int getNumerador() { return numerador; }

    /** @return el denominador, ya simplificado (siempre positivo) */
    public int getDenominador() { return denominador; }

    /**
     * Suma este racional con otro.
     *
     * @param otro el racional que se suma
     * @return un Racional nuevo con el resultado, ya simplificado
     */
    public Racional sumar(Racional otro) {
        return new Racional(numerador * otro.denominador + otro.numerador * denominador,
                denominador * otro.denominador);
    }

    /**
     * Resta a este racional otro racional.
     *
     * @param otro el racional que se resta
     * @return un Racional nuevo con el resultado, ya simplificado
     */
    public Racional restar(Racional otro) {
        return new Racional(numerador * otro.denominador - otro.numerador * denominador,
                denominador * otro.denominador);
    }

    /**
     * Multiplica este racional por otro.
     *
     * @param otro el racional por el que se multiplica
     * @return un Racional nuevo con el resultado, ya simplificado
     */
    public Racional multiplicar(Racional otro) {
        return new Racional(numerador * otro.numerador, denominador * otro.denominador);
    }

    /**
     * Divide este racional entre otro.
     *
     * @param otro el racional entre el que se divide (su numerador no debe ser 0)
     * @return un Racional nuevo con el resultado, ya simplificado, o
     *         null si otro vale 0 (no se puede dividir entre 0)
     */
    public Racional dividir(Racional otro) {
        if (otro.numerador == 0) {
            System.out.println("No se puede dividir entre 0.");
            return null;
        }
        return new Racional(numerador * otro.denominador, denominador * otro.numerador);
    }

    /**
     * Comprueba si este racional representa el mismo valor que otro, aunque
     * estén escritos con numerador y denominador distintos (por ejemplo,
     * 1/2 y 2/4).
     * <p>
     * Dos fracciones a/b y c/d son iguales si a*d == b*c.
     *
     * @param otro el racional con el que se compara
     * @return true si representan el mismo valor; false en caso contrario
     */
    public boolean esIgual(Racional otro) {
        return numerador * otro.denominador == otro.numerador * denominador;
    }

    /**
     * Representa el racional como texto: "numerador/denominador", o
     * solo el numerador si el denominador es 1 (número entero).
     *
     * @return la representación en texto del racional
     */
    @Override
    public String toString() {
        return denominador == 1 ? String.valueOf(numerador) : numerador + "/" + denominador;
    }
}