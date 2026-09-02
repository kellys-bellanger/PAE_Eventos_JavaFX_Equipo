package ni.edu.uam.reto3kyr;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ArtesaniasApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Se cambió HelloApplication.class por ArtesaniasApplication.class
        FXMLLoader fxmlLoader = new FXMLLoader(ArtesaniasApplication.class.getResource("/ni/edu/uam/reto3kyr/TiendaArtesaniasView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 750, 500);
        stage.setTitle("Bienvenido a la Tienda de Artesanias");
        stage.setScene(scene);
        stage.show();
    }
}