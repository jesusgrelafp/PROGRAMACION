package tema7.practica09.compra;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 09.2: lista de la compra guardada en fichero. */
public class ListaCompra extends Application {

    @Override
    public void start(Stage ventana) throws Exception {
        Parent raiz = FXMLLoader.load(getClass().getResource("compra.fxml"));
        ventana.setScene(new Scene(raiz));
        ventana.setTitle("Lista de la compra");
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
