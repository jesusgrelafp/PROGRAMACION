package tema6.practica03;

/** Práctica 3: prueba de la clase Validador con casos correctos e incorrectos. */
public class App {
    public static void main(String[] args) {
        System.out.println("=== 1. DNI ===");
        for (String s : new String[]{"12345678Z", "1234567Z", "12345678z"}) {
            System.out.println(s + " -> " + Validador.esDni(s));
        }

        System.out.println("\n=== 2. Teléfono ===");
        for (String s : new String[]{"981123456", "612345678", "512345678", "98112345"}) {
            System.out.println(s + " -> " + Validador.esTelefono(s));
        }

        System.out.println("\n=== 3. Matrícula ===");
        for (String s : new String[]{"1234 BCD", "1234BCD", "1234 ABC", "123 BCD"}) {
            System.out.println(s + " -> " + Validador.esMatricula(s));
        }

        System.out.println("\n=== 4. Fechas ===");
        System.out.println(Validador.extraerFechas("Examen el 15/02/2027 y recuperación el 10/06/2027."));

        System.out.println("\n=== 5. Correos ===");
        System.out.println(Validador.ocultarCorreos("Escribe a ana.perez@fp.es o a pepe@fp.es"));

        System.out.println("\n=== 6. Iniciales ===");
        System.out.println(Validador.iniciales("Ana Pérez López"));
    }
}
