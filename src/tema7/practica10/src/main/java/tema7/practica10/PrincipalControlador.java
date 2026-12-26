package tema7.practica10;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Controlador de la ventana principal: tabla y ficha del contacto. */
public class PrincipalControlador {

    private final Persistencia persistencia = new Persistencia(Path.of("datos"));
    private Agenda agenda = new Agenda(List.of());
    private boolean cargaCorrecta = true;

    @FXML private TextField buscador;
    @FXML private TableView<Contacto> tabla;
    @FXML private TableColumn<Contacto, String> colNombre;
    @FXML private TableColumn<Contacto, String> colTelefono;
    @FXML private TableColumn<Contacto, String> colCorreo;
    @FXML private Button botonEliminar;
    @FXML private ImageView foto;
    @FXML private Label nombre;
    @FXML private Label telefono;
    @FXML private Label correo;
    @FXML private Label web;

    @FXML
    private void initialize() {
        // Qué dato del contacto muestra cada columna
        colNombre.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getNombre()));
        colTelefono.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getTelefono()));
        colCorreo.setCellValueFactory(f -> new SimpleStringProperty(f.getValue().getCorreo()));

        tabla.getSelectionModel().selectedItemProperty()
             .addListener((obs, anterior, nuevo) -> mostrar(nuevo));
        botonEliminar.disableProperty().bind(
                tabla.getSelectionModel().selectedItemProperty().isNull());
        buscador.textProperty().addListener((obs, anterior, nuevo) -> actualizarTabla());

        try {
            agenda = new Agenda(persistencia.cargar());
        } catch (IOException e) {
            cargaCorrecta = false;      // no sobrescribiremos un fichero que no pudimos leer
            mostrarError("No se pudieron cargar los contactos. "
                       + "Los cambios de esta sesión no se guardarán: " + e.getMessage());
        }
        actualizarTabla();
        mostrar(null);
    }

    /** Muestra los contactos cuyo nombre contiene el texto del buscador. */
    private void actualizarTabla() {
        String filtro = buscador.getText().toLowerCase();
        tabla.setItems(FXCollections.observableArrayList(
                agenda.getContactos().stream()
                      .filter(c -> c.getNombre().toLowerCase().contains(filtro))
                      .toList()));
    }

    /** Ficha del contacto. Con null se muestra vacía. */
    private void mostrar(Contacto c) {
        nombre.setText(c == null ? "Selecciona un contacto" : c.getNombre());
        telefono.setText(c == null ? "" : c.getTelefono());
        correo.setText(c == null ? "" : c.getCorreo());
        web.setText(c == null ? "" : c.getWeb());
        foto.setImage(imagenDe(c));
    }

    private Image imagenDe(Contacto c) {
        if (c != null && c.getImagen() != null) {
            Path ruta = persistencia.rutaImagen(c.getImagen());
            if (Files.exists(ruta)) return new Image(ruta.toUri().toString());
        }
        return new Image(getClass().getResource("defecto.png").toExternalForm());
    }

    @FXML
    private void nuevo() {
        try {
            FXMLLoader cargador = new FXMLLoader(getClass().getResource("formulario.fxml"));
            Stage ventana = new Stage();
            ventana.setScene(new Scene(cargador.load()));
            ventana.setTitle("Nuevo contacto");
            ventana.initOwner(tabla.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);    // bloquea la ventana principal

            FormularioControlador formulario = cargador.getController();
            formulario.preparar(agenda, persistencia);
            ventana.showAndWait();                          // espera a que se cierre

            Contacto creado = formulario.getContacto();     // null si se cancela
            if (creado != null) {
                agenda.anadir(creado);
                buscador.clear();
                actualizarTabla();
                tabla.getSelectionModel().select(creado);
            }
        } catch (IOException e) {
            mostrarError("No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void eliminar() {
        Contacto c = tabla.getSelectionModel().getSelectedItem();
        Alert pregunta = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar a " + c.getNombre() + "?", ButtonType.YES, ButtonType.NO);
        pregunta.setHeaderText(null);
        if (pregunta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            agenda.eliminar(c);
            actualizarTabla();
        }
    }

    /** Lo llama ContactosApp al cerrar. Devuelve false si no se ha podido guardar. */
    public boolean guardar() {
        if (!cargaCorrecta) return true;
        try {
            persistencia.guardar(agenda.getContactos());
            return true;
        } catch (IOException e) {
            Alert pregunta = new Alert(Alert.AlertType.CONFIRMATION,
                    "No se pudo guardar: " + e.getMessage() + "\n¿Salir sin guardar?",
                    ButtonType.YES, ButtonType.NO);
            return pregunta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
        }
    }

    private void mostrarError(String mensaje) {
        new Alert(Alert.AlertType.ERROR, mensaje).showAndWait();
    }
}
