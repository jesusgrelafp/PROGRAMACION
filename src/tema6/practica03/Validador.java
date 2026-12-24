package tema6.practica03;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Métodos estáticos para validar y procesar textos con expresiones regulares. */
public class Validador {

    /** Ocho dígitos y una letra mayúscula. Solo comprueba el formato, no si la letra es la correcta. */
    public static boolean esDni(String s) {
        return s.matches("\\d{8}[A-Z]");
    }

    /** Nueve dígitos que empiezan por 6, 7, 8 o 9. */
    public static boolean esTelefono(String s) {
        return s.matches("[6-9]\\d{8}");
    }

    /** Cuatro dígitos, un espacio opcional y tres letras mayúsculas que no sean vocales. */
    public static boolean esMatricula(String s) {
        return s.matches("\\d{4} ?[B-DF-HJ-NP-TV-Z]{3}");
    }

    /** Devuelve todas las fechas con formato dd/mm/aaaa que aparecen en el texto. */
    public static List<String> extraerFechas(String texto) {
        List<String> fechas = new ArrayList<>();
        Pattern p = Pattern.compile("\\d{2}/\\d{2}/\\d{4}");
        Matcher m = p.matcher(texto);
        while (m.find()) {
            fechas.add(m.group());
        }
        return fechas;
    }

    /** Sustituye el usuario de cada correo por ***. */
    public static String ocultarCorreos(String texto) {
        return texto.replaceAll("[\\w.]+@", "***@");
    }

    /** Iniciales de un nombre completo: "Ana Pérez López" -> "A.P.L." */
    public static String iniciales(String nombre) {
        StringBuilder sb = new StringBuilder();
        for (String palabra : nombre.trim().split("\\s+")) {
            sb.append(Character.toUpperCase(palabra.charAt(0))).append('.');
        }
        return sb.toString();
    }
}
