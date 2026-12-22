package tema5.practica04;

/** Práctica 4: prueba de la clase Triangulo. */
public class App {
    public static void main(String[] args) {
        Triangulo[] triangulos = {
            new Triangulo(new Punto2D(0, 0), new Punto2D(1, 0), new Punto2D(0, 1)),             // isósceles
            new Triangulo(new Punto2D(0, 0), new Punto2D(2, 0), new Punto2D(1, Math.sqrt(3))),     // equilátero
            new Triangulo(new Punto2D(0, 0), new Punto2D(4, 0), new Punto2D(0, 3)),             // escaleno
            new Triangulo(new Punto2D(0, 0), new Punto2D(1, 1), new Punto2D(2, 2))              // puntos alineados
        };
        for (Triangulo t : triangulos) {
            System.out.println(t);
            System.out.println("¿Es triángulo? " + t.esTriangulo() + " | tipo guardado: " + t.getTipo());
            System.out.println();
        }
    }
}
