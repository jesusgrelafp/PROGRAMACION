package tema7.practica09.reserva;

import java.time.LocalDate;

/** Modelo: una reserva. La fecha se guarda en formato ISO (2027-01-15). */
public record Reserva(String profesor, String aula, LocalDate fecha, boolean proyector) {

    public String aCsv() {
        return profesor.replace(';', ' ') + ";" + aula + ";" + fecha + ";" + proyector;
    }

    public static Reserva desdeCsv(String linea) {
        String[] c = linea.split(";");
        return new Reserva(c[0], c[1], LocalDate.parse(c[2]), Boolean.parseBoolean(c[3]));
    }

    public boolean coincideCon(Reserva otra) {
        return aula.equals(otra.aula) && fecha.equals(otra.fecha);
    }
}
