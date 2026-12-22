package tema5.practica03;

/** Vehículo base del concesionario. */
public class Coche {
    protected int velocidad;
    protected double precioBase;
    protected String color;

    public Coche(int velocidad, double precioBase, String color) {
        this.velocidad = velocidad;
        this.precioBase = precioBase;
        this.color = color;
    }

    /** @return precio de venta; en Coche coincide con el precio base */
    public double getPrecioVenta() {
        return precioBase;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + color + " (" + velocidad + " km/h)";
    }
}
