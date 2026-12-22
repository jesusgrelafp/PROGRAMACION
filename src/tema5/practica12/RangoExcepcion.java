package tema5.practica12;

import java.util.Scanner;

/** Apartado 4: la validación de una entrada del usuario se hace con una excepción, no con assert. */
public class RangoExcepcion {

    public static int leerNumero(Scanner sc) {
        int numero = sc.nextInt();
        if (numero < 0 || numero > 10) {
            throw new IllegalArgumentException("Número fuera de rango: " + numero);
        }
        return numero;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entre 0 y 10: ");
        try {
            System.out.println("Has introducido " + leerNumero(sc));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
