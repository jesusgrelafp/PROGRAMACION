package tema7.practica09.escurridizo;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.util.Random;

public class EscurridizoControlador {

    private final Partida partida = new Partida();
    private final Random azar = new Random();
    private Timeline animacion;

    @FXML private Pane zona;
    @FXML private Button boton;
    @FXML private Button botonEmpezar;
    @FXML private Label info;

    @FXML
    private void empezar() {
        partida.empezar();
        boton.setVisible(true);
        botonEmpezar.setDisable(true);
        info.setText("Aciertos: 0 de " + Partida.ACIERTOS_PARA_GANAR);
        mover();
        programarMovimiento();
    }

    @FXML
    private void acertar() {
        partida.acertar();
        if (partida.haTerminado()) {
            animacion.stop();
            boton.setVisible(false);
            botonEmpezar.setDisable(false);
            info.setText(String.format("¡Conseguido en %.2f segundos!", partida.getSegundos()));
        } else {
            info.setText("Aciertos: " + partida.getAciertos() + " de " + Partida.ACIERTOS_PARA_GANAR);
            mover();
            programarMovimiento();              // con la nueva velocidad
        }
    }

    /** Timeline ejecuta mover() cada cierto tiempo sin bloquear la ventana. */
    private void programarMovimiento() {
        if (animacion != null) animacion.stop();
        Duration intervalo = Duration.seconds(1 / partida.getMovimientosPorSegundo());
        animacion = new Timeline(new KeyFrame(intervalo, e -> mover()));
        animacion.setCycleCount(Animation.INDEFINITE);
        animacion.play();
    }

    private void mover() {
        boton.setLayoutX(azar.nextDouble() * (zona.getWidth() - boton.getWidth()));
        boton.setLayoutY(azar.nextDouble() * (zona.getHeight() - boton.getHeight()));
    }
}
