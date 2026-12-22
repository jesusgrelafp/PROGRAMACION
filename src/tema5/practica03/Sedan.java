package tema5.practica03;

public class Sedan extends Coche {
    private double longitud;   // en centímetros

    public Sedan(int velocidad, double precioBase, String color, double longitud) {
        super(velocidad, precioBase, color);
        this.longitud = longitud;
    }

    /** 5 % de descuento si mide más de 450 cm; si no, 10 %. */
    @Override
    public double getPrecioVenta() {
        double descuento = (longitud > 450) ? 0.05 : 0.10;
        return super.getPrecioVenta() * (1 - descuento);
    }
}
