package tema5.practica09;

import java.util.Objects;

/** Libro con equals(), hashCode() y toString() sobrescritos. */
public class Libro {
    private String titulo;
    private String autor;
    private int anio;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnio() { return anio; }

    @Override
    public String toString() {
        return titulo + " (" + autor + ", " + anio + ")";
    }

    /** Dos libros son iguales si tienen el mismo título y el mismo autor. El año no cuenta. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Libro otro = (Libro) obj;
        return Objects.equals(titulo, otro.titulo) && Objects.equals(autor, otro.autor);
    }

    /** Coherente con equals(): usa los mismos atributos. */
    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor);
    }
}
