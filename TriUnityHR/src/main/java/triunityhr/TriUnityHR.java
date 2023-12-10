package triunityhr;

import com.mongodb.MongoClientURI;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class TriUnityHR extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(TriUnityHR.class.getResource("view/dashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 500);
        stage.setResizable(false);
        stage.setTitle("TriUnityHR");
        stage.setScene(scene);
        Image icon = new Image(Objects.requireNonNull(getClass().getResourceAsStream("resources/isotipo.png")));
        stage.getIcons().add(icon);
        stage.show();
    }
}
