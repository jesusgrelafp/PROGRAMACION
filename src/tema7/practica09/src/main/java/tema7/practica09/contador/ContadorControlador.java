package tema7.practica09.contador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ContadorControlador {

    private final Contador contador = new Contador();

    @FXML private Label etiqueta;
    @FXML private Button botonDecrementar;

    /** Se ejecuta al cargar el FXML, con los atributos @FXML ya asignados. */
    @FXML
    private void initialize() {
        actualizar();
    }

    @FXML
    private void incrementar() {
        contador.incrementar();
        actualizar();
    }

    @FXML
    private void decrementar() {
        contador.decrementar();
        actualizar();
    }

    @FXML
    private void reiniciar() {
        contador.reiniciar();
        actualizar();
    }

    private void actualizar() {
        etiqueta.setText("Contador: " + contador.getValor());
        botonDecrementar.setDisable(contador.getValor() == 0);
    }
}
