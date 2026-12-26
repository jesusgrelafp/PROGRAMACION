package tema7.practica09.tresenraya;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 09.4 (ampliación): tres en raya con hoja de estilos. */
public class TresEnRayaApp extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("tresenraya.fxml"));
        ventana.setScene(new Scene(raiz));
        ventana.setTitle("Tres en raya");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
