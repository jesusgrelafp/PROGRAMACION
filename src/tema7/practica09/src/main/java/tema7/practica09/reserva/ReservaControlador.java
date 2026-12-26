package tema7.practica09.reserva;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

/** Los nombres de los atributos y métodos son los indicados en el panel Code de Scene Builder. */
public class ReservaControlador {

    private final Reservas reservas = new Reservas(Path.of("reservas.csv"));

    @FXML private TextField campoProfesor;
    @FXML private ComboBox<String> comboAula;
    @FXML private DatePicker fecha;
    @FXML private CheckBox checkProyector;
    @FXML private Button botonReservar;
    @FXML private Label estado;

    @FXML
    private void initialize() {
        comboAula.getItems().addAll("Aula 1", "Aula 2", "Taller");
        // Reservar permanece desactivado mientras falte algún dato
        botonReservar.disableProperty().bind(campoProfesor.textProperty().isEmpty()
                .or(comboAula.valueProperty().isNull())
                .or(fecha.valueProperty().isNull()));
    }

    @FXML
    private void reservar() {
        if (campoProfesor.getText().isBlank()) {
            estado.setText("Escribe el nombre");
            return;
        }
        if (fecha.getValue().isBefore(LocalDate.now())) {
            estado.setText("La fecha ya ha pasado");
            return;
        }
        Reserva r = new Reserva(campoProfesor.getText().trim(), comboAula.getValue(),
                fecha.getValue(), checkProyector.isSelected());
        try {
            if (reservas.anadir(r)) {
                limpiar();
                estado.setText("Reservado: " + r.aula() + ", " + r.fecha());
            } else {
                estado.setText("Esa aula ya está reservada ese día");
            }
        } catch (IOException e) {
            new Alert(Alert.AlertType.ERROR, "No se pudo guardar: " + e.getMessage()).showAndWait();
        }
    }

    @FXML
    private void limpiar() {
        campoProfesor.clear();
        comboAula.setValue(null);
        fecha.setValue(null);
        checkProyector.setSelected(false);
        estado.setText("Rellena los datos");
    }
}
