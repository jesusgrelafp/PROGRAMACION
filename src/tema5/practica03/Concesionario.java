package tema5.practica03;

import java.util.ArrayList;

/** Práctica 3: polimorfismo con un ArrayList de Coche. */
public class Concesionario {
    public static void main(String[] args) {
        ArrayList<Coche> vehiculos = new ArrayList<>();
        vehiculos.add(new Coche(180, 15000, "rojo"));
        vehiculos.add(new Camion(110, 60000, "blanco", 3500));
        vehiculos.add(new Camion(120, 40000, "gris", 1800));
        vehiculos.add(new Ford(190, 22000, "azul", 2024, 1500));
        vehiculos.add(new Sedan(200, 30000, "negro", 460));
        vehiculos.add(new Sedan(185, 25000, "verde", 430));

        double total = 0;
        for (Coche c : vehiculos) {
            double precio = c.getPrecioVenta();   // se ejecuta la versión de cada clase
            System.out.printf("%-35s %10.2f €%n", c, precio);
            total += precio;
        }
        System.out.printf("%-35s %10.2f €%n", "TOTAL", total);
    }
}
