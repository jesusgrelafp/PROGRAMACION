package tema7.practica05;

import java.io.*;
import java.util.*;

/** Prácticas 05.2, 05.3 y 05.5: agenda de contactos persistente. */
public class Agenda implements Serializable {

    private static final long serialVersionUID = 1L;

    // La clave es el correo en minúsculas: el mapa garantiza que no se repita
    private final Map<String, Contacto> contactos = new LinkedHashMap<>();

    /** Devuelve false si ya existe un contacto con ese correo. */
    public boolean anadir(Contacto c) {
        return contactos.putIfAbsent(c.getCorreo().toLowerCase(), c) == null;
    }

    /** Contactos cuyo nombre contiene el texto. */
    public List<Contacto> buscar(String texto) {
        List<Contacto> encontrados = new ArrayList<>();
        for (Contacto c : contactos.values())
            if (c.getNombre().toLowerCase().contains(texto.toLowerCase())) encontrados.add(c);
        return encontrados;
    }

    public boolean eliminar(String correo) {
        return contactos.remove(correo.toLowerCase()) != null;
    }

    public List<Contacto> listar() {
        return new ArrayList<>(contactos.values());     // copia: protege la colección interna
    }

    // ---------- Serialización ----------
    public void guardar(String fichero) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(fichero)))) {
            out.writeObject(this);                      // la agenda y todos sus contactos
        }
    }

    public static Agenda cargar(String fichero) throws IOException {
        if (!new File(fichero).exists()) return new Agenda();   // primera ejecución
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(fichero)))) {
            return (Agenda) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("El fichero no contiene una agenda", e);
        }
    }

    // ---------- Ampliación: CSV ----------
    public void exportarCsv(String fichero) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(fichero)))) {
            for (Contacto c : contactos.values())
                pw.println(c.getNombre() + ";" + c.getTelefono() + ";" + c.getCorreo());
        }
    }

    /** Devuelve cuántos contactos se han añadido. Ignora repetidos y líneas incorrectas. */
    public int importarCsv(String fichero) throws IOException {
        int anadidos = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] c = linea.split(";");
                if (c.length == 3 && anadir(new Contacto(c[0], c[1], c[2]))) anadidos++;
            }
        }
        return anadidos;
    }
}
