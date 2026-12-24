package tema6.practica01;

import java.util.ArrayList;
import java.util.Iterator;

/** Al implementar Iterable, un Grupo se puede recorrer con un for-each. */
public class Grupo implements Iterable<Alumno> {
    private String nombre;
    private ArrayList<Alumno> alumnos;

    public Grupo(String nombre) {
        this.nombre = nombre;
        this.alumnos = new ArrayList<>();
    }

    public String getNombre() { return nombre; }

    public void agregar(Alumno a) {
        alumnos.add(a);
    }

    /** Elimina a los alumnos menores de 18 años. */
    public void eliminarMenores() {
        Iterator<Alumno> it = alumnos.iterator();
        while (it.hasNext()) {
            if (it.next().getEdad() < 18) it.remove();
        }
    }

    @Override
    public Iterator<Alumno> iterator() {
        return alumnos.iterator();   // reutilizamos el iterador del ArrayList
    }
}
