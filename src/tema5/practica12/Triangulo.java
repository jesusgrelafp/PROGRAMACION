package tema5.practica12;

/** Apartado 3: Triangulo de la Práctica 4 (simplificado) con una postcondición en perimetro(). */
public class Triangulo extends Figura2D {
    private Punto2D p1, p2, p3;

    public Triangulo(Punto2D p1, Punto2D p2, Punto2D p3) {
        super(3);
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    @Override
    public double area() {
        double a = Punto2D.distancia(p1, p2), b = Punto2D.distancia(p2, p3), c = Punto2D.distancia(p3, p1);
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double perimetro() {
        double resultado = Punto2D.distancia(p1, p2) + Punto2D.distancia(p2, p3) + Punto2D.distancia(p3, p1);
        assert resultado > 0 : "El perímetro debe ser mayor que 0 y es " + resultado;   // postcondición
        return resultado;
    }

    public static void main(String[] args) {
        Triangulo t = new Triangulo(new Punto2D(0, 0), new Punto2D(1, 0), new Punto2D(0, 1));
        System.out.println("Perímetro: " + t.perimetro());
        Triangulo degenerado = new Triangulo(new Punto2D(2, 2), new Punto2D(2, 2), new Punto2D(2, 2));
        System.out.println("Perímetro: " + degenerado.perimetro());   // con -ea salta el AssertionError
    }
}
