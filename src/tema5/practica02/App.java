package tema5.practica02;

/** Práctica 2: sobrescritura, polimorfismo y casting. */
public class App {
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        Persona p1 = new Persona("Ana");
        Persona p2 = new Estudiante("Luis");               // casting implícito (hija -> padre)
        Persona p3 = new EstudianteInternacional("Marie");

        System.out.println("=== Apartado 2: polimorfismo ===");
        p1.miMetodo("hola");
        p2.miMetodo("hola");
        p3.miMetodo("hola");

        System.out.println("\n=== Apartado 3: métodos static (ocultación) ===");
        p1.metodoEstatico();
        p2.metodoEstatico();
        p3.metodoEstatico();
        // Lo correcto es llamarlos con el nombre de la clase:
        Estudiante.metodoEstatico();

        System.out.println("\n=== Apartado 4: casting explícito incorrecto ===");
        Persona p4 = new Profesor("Xoán");
        try {
            Estudiante e = (Estudiante) p4;   // compila, pero p4 es un Profesor
            e.miMetodo("no llega a ejecutarse");
        } catch (ClassCastException ex) {
            System.out.println("ClassCastException: " + ex.getMessage());
        }

        System.out.println("\n=== Apartado 5: instanceof antes del casting ===");
        Persona[] personas = {p1, p2, p3, p4};
        for (Persona p : personas) {
            if (p instanceof Estudiante) {
                Estudiante e = (Estudiante) p;
                System.out.println(e.getNombre() + " es Estudiante");
            } else {
                System.out.println(p.getNombre() + " no es Estudiante");
            }
        }
    }
}
