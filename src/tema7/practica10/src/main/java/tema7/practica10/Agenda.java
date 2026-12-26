package tema7.practica10;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** Modelo: colección de contactos y reglas de validación. */
public class Agenda {

    private final List<Contacto> contactos = new ArrayList<>();

    public Agenda(Collection<Contacto> iniciales) {
        contactos.addAll(iniciales);
    }

    /** Devuelve el mensaje de error, o null si los datos son correctos. */
    public String validar(String nombre, String correo, String telefono) {
        if (nombre.isBlank()) return "El nombre es obligatorio";
        if (!correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) return "El correo no es válido";
        if (!telefono.matches("\\+?[0-9 ]{9,15}")) return "El teléfono no es válido";
        for (Contacto c : contactos)
            if (c.getCorreo().equalsIgnoreCase(correo)) return "Ya existe un contacto con ese correo";
        return null;
    }

    public void anadir(Contacto c)    { contactos.add(c); }
    public void eliminar(Contacto c)  { contactos.remove(c); }
    public List<Contacto> getContactos() { return new ArrayList<>(contactos); }
}
