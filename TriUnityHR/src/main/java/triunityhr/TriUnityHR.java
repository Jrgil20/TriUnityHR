package triunityhr;

import com.mongodb.MongoClient; //Revisar todos lo relacionado a mongodb
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

import org.bson.Document;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    public static void main(String[] args) {
        String uri = "mongodb+srv://papu1:K1Xh09m8LMftgu0p@firstcluster.dxjcmk2.mongodb.net/";
        Document doc = new Document("Hola", "Mundo");
        /*
         * MongoClientURI clienteURI = new MongoClientURI(uri);
         * MongoClient cliente = new MongoClient(clienteURI);
         * MongoDatabase mongoDB = cliente.getDatabase("MongoDB");
         * MongoCollection<Document> collection = mongoDB.getCollection("prueba");
         * collection.insertOne(doc);
         */
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/view/login.fxml")));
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