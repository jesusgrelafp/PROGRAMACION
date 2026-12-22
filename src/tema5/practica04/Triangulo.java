package tema5.practica04;

/** Triángulo definido por tres puntos. Práctica 4. */
public class Triangulo extends Figura2D {
    public static final String NO_TRIANGULO = "NO_TRIANGULO";
    public static final String EQUILATERO = "EQUILATERO";
    public static final String ISOSCELES = "ISOSCELES";
    public static final String ESCALENO = "ESCALENO";

    /** Margen para comparar lados de tipo double. */
    private static final double TOLERANCIA = 1e-9;

    private Punto2D p1, p2, p3;
    private String tipo;   // apartado 5: se calcula al crear el triángulo

    public Triangulo(Punto2D p1, Punto2D p2, Punto2D p3) {
        super(3);
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.tipo = tipoTriangulo();
    }

    private double ladoA() { return Punto2D.distancia(p1, p2); }
    private double ladoB() { return Punto2D.distancia(p2, p3); }
    private double ladoC() { return Punto2D.distancia(p3, p1); }

    @Override
    public double area() {
        double a = ladoA(), b = ladoB(), c = ladoC();
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    /** Apartado 1: suma de los tres lados. */
    public double perimetro() {
        return ladoA() + ladoB() + ladoC();
    }

    /** Apartado 2: cada lado debe ser menor que la suma de los otros dos. */
    public boolean esTriangulo() {
        double a = ladoA(), b = ladoB(), c = ladoC();
        return a + TOLERANCIA < b + c && b + TOLERANCIA < a + c && c + TOLERANCIA < a + b;
    }

    /** Apartado 3: tipo según los lados. */
    public String tipoTriangulo() {
        if (!esTriangulo()) {
            return NO_TRIANGULO;
        }
        boolean ab = iguales(ladoA(), ladoB());
        boolean bc = iguales(ladoB(), ladoC());
        boolean ca = iguales(ladoC(), ladoA());
        if (ab && bc) {
            return EQUILATERO;
        }
        if (ab || bc || ca) {
            return ISOSCELES;
        }
        return ESCALENO;
    }

    private static boolean iguales(double x, double y) {
        return Math.abs(x - y) < TOLERANCIA;
    }

    public String getTipo() {
        return tipo;
    }

    private static double redondear(double x) {
        return Math.round(x * 10) / 10.0;
    }

    private String tipoEnTexto() {
        switch (tipo) {
            case EQUILATERO: return "equilátero";
            case ISOSCELES:  return "isósceles";
            case ESCALENO:   return "escaleno";
            default:         return "no triángulo";
        }
    }

    /** Apartado 4. */
    @Override
    public String toString() {
        return "El Triángulo es de tipo " + tipoEnTexto()
                + ", de área " + redondear(area())
                + " y perímetro " + redondear(perimetro()) + "\n"
                + "Sus puntos son: p1" + p1 + ", p2" + p2 + ", p3" + p3;
    }
}
