package tema6.practica04;

public class Venta {
    private String producto;
    private String categoria;
    private int unidades;
    private double precio;

    public Venta(String producto, String categoria, int unidades, double precio) {
        this.producto = producto;
        this.categoria = categoria;
        this.unidades = unidades;
        this.precio = precio;
    }

    public String getProducto() { return producto; }
    public String getCategoria() { return categoria; }
    public int getUnidades() { return unidades; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return producto + " (" + unidades + " x " + precio + " €)";
    }
}
