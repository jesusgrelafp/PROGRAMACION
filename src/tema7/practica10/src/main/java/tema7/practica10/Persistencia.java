package tema7.practica10;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Único punto de acceso a los ficheros. En la UD8 bastará con cambiar esta
 * clase para guardar los contactos en una base de datos.
 */
public class Persistencia {

    private final Path fichero;
    private final Path carpetaImagenes;

    public Persistencia(Path carpeta) {
        fichero = carpeta.resolve("contactos.dat");
        carpetaImagenes = carpeta.resolve("imagenes");
    }

    public void guardar(List<Contacto> contactos) throws IOException {
        Files.createDirectories(fichero.getParent());
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(fichero)))) {
            out.writeObject(new ArrayList<>(contactos));
        }
    }

    @SuppressWarnings("unchecked")      // el casting a List<Contacto> no se puede comprobar
    public List<Contacto> cargar() throws IOException {
        if (Files.notExists(fichero)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(fichero)))) {
            return (List<Contacto>) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("El fichero no contiene contactos", e);
        }
    }

    /** Copia la imagen a la carpeta del proyecto y devuelve su nuevo nombre. */
    public String copiarImagen(File origen) throws IOException {
        Files.createDirectories(carpetaImagenes);
        String nombre = origen.getName();
        String extension = nombre.substring(nombre.lastIndexOf('.')).toLowerCase();
        // Nombre único: dos contactos pueden elegir ficheros con el mismo nombre
        String nuevo = java.util.UUID.randomUUID() + extension;
        Files.copy(origen.toPath(), carpetaImagenes.resolve(nuevo));
        return nuevo;
    }

    public Path rutaImagen(String nombre) {
        return carpetaImagenes.resolve(nombre);
    }
}
