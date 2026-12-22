package tema5.practica12;

import java.util.Scanner;

/**
 * Apartado 1: comprobar con assert que el número está entre 0 y 10.
 * Ejecútalo con y sin -ea (VM options en IntelliJ).
 */
public class RangoAssert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entre 0 y 10: ");
        int numero = sc.nextInt();

        assert numero >= 0 && numero <= 10 : "Número fuera de rango: " + numero;

        System.out.println("Has introducido " + numero);
    }
}
