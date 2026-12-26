package tema7.practica09.contador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 09.1: contador ampliado. */
public class ContadorApp extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("contador.fxml"));
        ventana.setScene(new Scene(raiz));
        ventana.setTitle("Contador");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
