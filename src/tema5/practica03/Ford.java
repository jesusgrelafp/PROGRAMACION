package tema5.practica03;

public class Ford extends Coche {
    private int anio;
    private double descuentoFabricante;

    public Ford(int velocidad, double precioBase, String color, int anio, double descuentoFabricante) {
        super(velocidad, precioBase, color);
        this.anio = anio;
        this.descuentoFabricante = descuentoFabricante;
    }

    /** Precio de Coche menos el descuento del fabricante. */
    @Override
    public double getPrecioVenta() {
        return super.getPrecioVenta() - descuentoFabricante;
    }

    @Override
    public String toString() {
        return super.toString() + " del año " + anio;
    }
}
