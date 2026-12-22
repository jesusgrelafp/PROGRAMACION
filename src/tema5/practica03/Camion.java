package tema5.practica03;

public class Camion extends Coche {
    private double peso;   // en kg

    public Camion(int velocidad, double precioBase, String color, double peso) {
        super(velocidad, precioBase, color);
        this.peso = peso;
    }

    /** 10 % de descuento si pesa más de 2000 kg; si no, 20 %. */
    @Override
    public double getPrecioVenta() {
        double descuento = (peso > 2000) ? 0.10 : 0.20;
        return super.getPrecioVenta() * (1 - descuento);
    }
}
