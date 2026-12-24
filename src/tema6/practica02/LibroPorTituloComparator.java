package tema6.practica02;

import java.util.Comparator;

/** Ordena por título y, si coincide, por isbn. */
public class LibroPorTituloComparator implements Comparator<Libro> {
    @Override
    public int compare(Libro l1, Libro l2) {
        int comparacion = l1.getTitulo().compareTo(l2.getTitulo());
        if (comparacion == 0) comparacion = l1.getIsbn().compareTo(l2.getIsbn());
        return comparacion;
    }
}
