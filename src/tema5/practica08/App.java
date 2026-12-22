package tema5.practica08;

import java.util.ArrayList;

/** Práctica 8: código para depurar con IntelliJ (ver README). */
public class App {
    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();
        animales.add(new Animal());
        animales.add(new Perro());
        animales.add(new Pitbull());
        for (Animal a : animales) {
            a.hacerRuido();                // breakpoint para los apartados 1 y 2
        }

        EstudianteInternacional e =        // breakpoint para el apartado 3
                new EstudianteInternacional("Marie", "Rúa do Franco 3", "IES Rosalía", 1, "Francia");
        System.out.println("Objeto creado: " + e.nombre); // breakpoint para el apartado 4
    }
}
