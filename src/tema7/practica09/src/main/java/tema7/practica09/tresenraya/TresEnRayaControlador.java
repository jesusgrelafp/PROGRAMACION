package tema7.practica09.tresenraya;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class TresEnRayaControlador {

    private final Tablero tablero = new Tablero();
    private final Button[] botones = new Button[9];

    @FXML private GridPane rejilla;
    @FXML private Label estado;

    @FXML
    private void initialize() {
        // Los nueve botones se crean por código: en el FXML habría que repetirlos
        for (int i = 0; i < 9; i++) {
            int pos = i;
            Button b = new Button();
            b.getStyleClass().add("casilla");
            b.setOnAction(e -> jugar(pos));
            botones[i] = b;
            rejilla.add(b, i % 3, i / 3);       // columna, fila
        }
        reiniciar();
    }

    private void jugar(int pos) {
        char ficha = tablero.getTurno();        // antes de jugar: después cambia el turno
        if (!tablero.jugar(pos)) return;
        botones[pos].setText(String.valueOf(ficha));
        botones[pos].getStyleClass().add(ficha == 'X' ? "ficha-x" : "ficha-o");
        actualizarEstado();
    }

    @FXML
    private void reiniciar() {
        tablero.reiniciar();
        for (Button b : botones) {
            b.setText("");
            b.getStyleClass().removeAll("ficha-x", "ficha-o");
        }
        actualizarEstado();
    }

    private void actualizarEstado() {
        if (tablero.getGanador() != ' ') estado.setText("Ha ganado " + tablero.getGanador());
        else if (tablero.haTerminado()) estado.setText("Empate");
        else estado.setText("Turno de " + tablero.getTurno());
    }
}
