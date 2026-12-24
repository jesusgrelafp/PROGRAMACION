package tema6.practica06;

import java.util.List;

public class Alumno {
    private String dni;
    private String nombre;
    private int edad;
    private List<Double> notas;

    public Alumno(String dni, String nombre, int edad, List<Double> notas) {
        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public List<Double> getNotas() { return notas; }

    /** Nota media, o 0 si el alumno todavía no tiene notas. */
    public double getMedia() {
        return notas.stream().mapToDouble(n -> n).average().orElse(0);
    }

    @Override
    public String toString() {
        return String.format("%s (%s), media: %.2f", nombre, dni, getMedia());
    }
}
