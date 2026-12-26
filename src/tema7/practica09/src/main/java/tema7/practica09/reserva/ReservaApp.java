package tema7.practica09.reserva;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 09.5: reserva de aulas, con la vista diseñada en Scene Builder. */
public class ReservaApp extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("reserva.fxml"));
        ventana.setScene(new Scene(raiz));
        ventana.setTitle("Reserva de aulas");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
