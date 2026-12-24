package tema6.practica01;

/** Su orden natural es por DNI, que es distinto para cada alumno. */
public class Alumno implements Comparable<Alumno> {
    private String nombre;
    private String dni;
    private int edad;

    public Alumno(String nombre, String dni, int edad) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public int getEdad() { return edad; }

    @Override
    public int compareTo(Alumno otro) {
        return this.dni.compareTo(otro.dni);
    }

    @Override
    public String toString() {
        return nombre + " (" + dni + ", " + edad + ")";
    }
}
