package tema7.practica09.reserva;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/** Modelo: guarda las reservas en un fichero e impide reservar dos veces lo mismo. */
public class Reservas {

    private final Path fichero;

    public Reservas(Path fichero) {
        this.fichero = fichero;
    }

    public List<Reserva> cargar() throws IOException {
        List<Reserva> lista = new ArrayList<>();
        if (Files.exists(fichero))
            for (String linea : Files.readAllLines(fichero)) lista.add(Reserva.desdeCsv(linea));
        return lista;
    }

    /** Devuelve false si esa aula ya está reservada ese día. */
    public boolean anadir(Reserva nueva) throws IOException {
        for (Reserva r : cargar())
            if (r.coincideCon(nueva)) return false;
        Files.writeString(fichero, nueva.aCsv() + System.lineSeparator(),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return true;
    }
}
