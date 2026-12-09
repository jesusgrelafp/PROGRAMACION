package tema4.practica13;

import java.util.ArrayList;
import tema4.practica10.Punto;

/**
 * Práctica extra 2: un gráfico formado por una lista de puntos (ArrayList),
 * continuación de la clase Punto de la Práctica 10.
 */
public class GraficoPuntos {
    private ArrayList<Punto> puntos;

    public GraficoPuntos() {
        puntos = new ArrayList<>();
    }

    public int getNumeroPuntos() {
        return puntos.size();
    }

    /** Añade el punto al final de la lista si es válido; si no, avisa por pantalla. */
    public void anadirPunto(Punto p) {
        if (!esValido(p)) {
            System.out.println("Punto no válido, no se añade: coordenadas negativas o repetido.");
            return;
        }
        puntos.add(p);
        System.out.println("Punto añadido correctamente.");
    }

    /** Elimina el último punto de la lista, si no está vacía. */
    public void eliminarUltimoPunto() {
        if (puntos.isEmpty()) {
            System.out.println("La lista ya está vacía.");
            return;
        }
        puntos.remove(puntos.size() - 1);
        System.out.println("Último punto eliminado.");
    }

    /** Recorre la lista con un foreach y muestra los datos de cada punto. */
    public void mostrarPuntos() {
        if (puntos.isEmpty()) {
            System.out.println("El gráfico no tiene puntos.");
            return;
        }
        for (Punto p : puntos) {
            p.mostrarDatos();
        }
    }

    private boolean esValido(Punto p) {
        if (p.getX() < 0 || p.getY() < 0) {
            return false;
        }
        for (Punto existente : puntos) {
            if (existente.getX() == p.getX() && existente.getY() == p.getY()) {
                return false;
            }
        }
        return true;
    }
}
