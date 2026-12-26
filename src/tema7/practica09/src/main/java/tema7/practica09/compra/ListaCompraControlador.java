package tema7.practica09.compra;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.nio.file.Path;

public class ListaCompraControlador {

    private final AlmacenLista almacen = new AlmacenLista(Path.of("compra.txt"));

    @FXML private TextField campo;
    @FXML private ListView<String> lista;
    @FXML private Button botonBorrar;

    @FXML
    private void initialize() {
        // Binding: Borrar solo está activo si hay un elemento seleccionado
        botonBorrar.disableProperty().bind(
                lista.getSelectionModel().selectedItemProperty().isNull());
        try {
            lista.getItems().addAll(almacen.cargar());
        } catch (IOException e) {
            mostrarError("No se pudo cargar la lista: " + e.getMessage());
        }
    }

    @FXML
    private void anadir() {
        String producto = campo.getText().trim();
        if (producto.isEmpty()) return;
        lista.getItems().add(producto);
        campo.clear();
        campo.requestFocus();
        guardar();
    }

    @FXML
    private void borrar() {
        // Por posición y no por texto: puede haber dos productos iguales
        lista.getItems().remove(lista.getSelectionModel().getSelectedIndex());
        guardar();
    }

    /** Guardamos tras cada cambio: no se pierde nada si el programa se cierra mal. */
    private void guardar() {
        try {
            almacen.guardar(lista.getItems());
        } catch (IOException e) {
            mostrarError("No se pudo guardar la lista: " + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        new Alert(Alert.AlertType.ERROR, mensaje).showAndWait();
    }
}
