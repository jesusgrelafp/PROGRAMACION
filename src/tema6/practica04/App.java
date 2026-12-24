package tema6.practica04;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Práctica 4: análisis de ventas con lambdas y streams. */
public class App {
    public static void main(String[] args) {
        List<Venta> ventas = new ArrayList<>();
        ventas.add(new Venta("Teclado", "Periféricos", 12, 25.5));
        ventas.add(new Venta("Ratón", "Periféricos", 30, 12.0));
        ventas.add(new Venta("Monitor", "Pantallas", 5, 150.0));
        ventas.add(new Venta("Portátil", "Equipos", 0, 700.0));
        ventas.add(new Venta("Ratón", "Periféricos", 8, 12.0));
        ventas.add(new Venta("Disco SSD", "Almacenamiento", 15, 60.0));
        ventas.add(new Venta("Memoria USB", "Almacenamiento", 40, 8.5));
        ventas.add(new Venta("Webcam", "Periféricos", 0, 35.0));

        System.out.println("=== 1. removeIf y forEach ===");
        ventas.removeIf(v -> v.getUnidades() == 0);
        ventas.forEach(v -> System.out.println(v));

        System.out.println("\n=== 2. Más de 10 unidades, por precio ===");
        List<Venta> grandes = ventas.stream()
                .filter(v -> v.getUnidades() > 10)
                .sorted((v1, v2) -> Double.compare(v1.getPrecio(), v2.getPrecio()))
                .collect(Collectors.toList());
        System.out.println(grandes);

        System.out.println("\n=== 3. Productos sin repetidos ===");
        String productos = ventas.stream()
                .map(v -> v.getProducto())
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));
        System.out.println(productos);

        System.out.println("\n=== 4. Importe total ===");
        double total = ventas.stream()
                .map(v -> v.getUnidades() * v.getPrecio())
                .reduce(0.0, (a, b) -> a + b);
        System.out.println(total + " €");

        System.out.println("\n=== 5. Ventas por categoría ===");
        Map<String, List<Venta>> porCategoria = ventas.stream()
                .collect(Collectors.groupingBy(v -> v.getCategoria()));
        porCategoria.forEach((categoria, lista) -> System.out.println(categoria + ": " + lista));
    }
}
