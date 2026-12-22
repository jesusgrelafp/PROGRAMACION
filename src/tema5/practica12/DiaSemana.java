package tema5.practica12;

/** Apartado 2: assert false en una rama que no debería ejecutarse nunca. */
public class DiaSemana {

    public static String nombreDia(int dia) {
        switch (dia) {
            case 1: return "lunes";
            case 2: return "martes";
            case 3: return "miércoles";
            case 4: return "jueves";
            case 5: return "viernes";
            case 6: return "sábado";
            case 7: return "domingo";
            default:
                assert false : "Día no válido: " + dia;
                return "desconocido";
        }
    }

    public static void main(String[] args) {
        for (int d = 1; d <= 8; d++) {
            System.out.println(d + " -> " + nombreDia(d));
        }
    }
}
