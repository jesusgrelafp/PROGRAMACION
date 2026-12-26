package tema7.practica10;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

/** Controlador del formulario de alta. */
public class FormularioControlador {

    private Agenda agenda;
    private Persistencia persistencia;
    private File imagenElegida;
    private Contacto contacto;              // resultado; null si se cancela

    @FXML private TextField nombre;
    @FXML private TextField correo;
    @FXML private TextField telefono;
    @FXML private TextField web;
    @FXML private Label nombreImagen;
    @FXML private Label error;

    /** Recibe lo que necesita de la ventana principal. */
    public void preparar(Agenda agenda, Persistencia persistencia) {
        this.agenda = agenda;
        this.persistencia = persistencia;
    }

    public Contacto getContacto() { return contacto; }

    @FXML
    private void elegirImagen() {
        FileChooser selector = new FileChooser();
        selector.setTitle("Imagen de perfil");
        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.jpg", "*.png"));
        File f = selector.showOpenDialog(nombre.getScene().getWindow());
        if (f != null) {
            imagenElegida = f;
            nombreImagen.setText(f.getName());
        }
    }

    @FXML
    private void guardar() {
        String n = nombre.getText().trim();
        String c = correo.getText().trim();
        String t = telefono.getText().trim();

        String mensaje = agenda.validar(n, c, t);
        if (mensaje != null) {
            error.setText(mensaje);
            return;                         // la ventana sigue abierta para corregir
        }
        try {
            // La imagen se copia al final, cuando ya sabemos que los datos son válidos
            String imagen = imagenElegida == null ? null : persistencia.copiarImagen(imagenElegida);
            contacto = new Contacto(n, c, t, web.getText().trim(), imagen);
            cerrar();
        } catch (IOException e) {
            error.setText("No se pudo copiar la imagen: " + e.getMessage());
        }
    }

    @FXML
    private void cerrar() {
        ((Stage) nombre.getScene().getWindow()).close();
    }
}
