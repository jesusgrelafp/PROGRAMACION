package tema7.practica10;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** Práctica 10: gestor de contactos. */
public class ContactosApp extends Application {

    private PrincipalControlador controlador;

    @Override
    public void start(Stage ventana) throws Exception {
        // Creamos el FXMLLoader para poder pedirle después el controlador
        FXMLLoader cargador = new FXMLLoader(getClass().getResource("principal.fxml"));
        Parent raiz = cargador.load();
        controlador = cargador.getController();

        ventana.setScene(new Scene(raiz));
        ventana.setTitle("Gestor de contactos");
        // Si no se puede guardar, consume() cancela el cierre de la ventana
        ventana.setOnCloseRequest(e -> { if (!controlador.guardar()) e.consume(); });
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
