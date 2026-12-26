package tema7.practica09.escurridizo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 09.3: el botón escurridizo. */
public class BotonEscurridizo extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("escurridizo.fxml"));
        ventana.setScene(new Scene(raiz));
        ventana.setTitle("El botón escurridizo");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
