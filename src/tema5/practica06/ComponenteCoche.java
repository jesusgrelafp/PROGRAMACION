package tema5.practica06;

/** Pieza de un coche. */
public class ComponenteCoche {
    protected String descripcion;
    protected double peso;    // kg
    protected double coste;   // €

    public ComponenteCoche(String descripcion, double peso, double coste) {
        this.descripcion = descripcion;
        this.peso = peso;
        this.coste = coste;
    }

    public void mostrar() {
        System.out.println(descripcion + " | " + peso + " kg | " + coste + " €");
    }
}
