package triunityhr;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import triunityhr.controller.GestionRH;
import triunityhr.controller.LoginControl;
import triunityhr.model.Empresa;

import java.io.IOException;
import java.util.Objects;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    public static Empresa empresa = new Empresa();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/view/login.fxml")));
            Parent root = loader.load();
            Scene scene = new Scene(root, 800, 500);
            stage.setResizable(false);
            stage.setTitle("TriUnityHR");
            stage.setScene(scene);
            Image icon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/isotipo.png")));
            stage.getIcons().add(icon);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}