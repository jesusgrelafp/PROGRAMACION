package tema7.practica10;

import java.io.Serializable;

/** Modelo: datos de un contacto. */
public class Contacto implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final String correo;
    private final String telefono;
    private final String web;
    private final String imagen;        // nombre del fichero en la carpeta de imágenes, o null

    public Contacto(String nombre, String correo, String telefono, String web, String imagen) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.web = web;
        this.imagen = imagen;
    }

    public String getNombre()   { return nombre; }
    public String getCorreo()   { return correo; }
    public String getTelefono() { return telefono; }
    public String getWeb()      { return web; }
    public String getImagen()   { return imagen; }
}
