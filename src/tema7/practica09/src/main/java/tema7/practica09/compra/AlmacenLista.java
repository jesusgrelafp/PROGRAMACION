package tema7.practica09.compra;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Modelo: lee y escribe la lista en un fichero de texto, un producto por línea. */
public class AlmacenLista {

    private final Path fichero;

    public AlmacenLista(Path fichero) {
        this.fichero = fichero;
    }

    public List<String> cargar() throws IOException {
        return Files.exists(fichero) ? Files.readAllLines(fichero) : List.of();
    }

    public void guardar(List<String> productos) throws IOException {
        Files.write(fichero, productos);
    }
}
