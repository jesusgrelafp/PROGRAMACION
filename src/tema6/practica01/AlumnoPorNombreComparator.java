package tema6.practica01;

import java.util.Comparator;

/** Orden alternativo: por nombre y, si coincide, por edad. No hace falta modificar la clase Alumno. */
public class AlumnoPorNombreComparator implements Comparator<Alumno> {
    @Override
    public int compare(Alumno a1, Alumno a2) {
        int comparacion = a1.getNombre().compareTo(a2.getNombre());
        if (comparacion == 0) comparacion = Integer.compare(a1.getEdad(), a2.getEdad());
        return comparacion;
    }
}
