package triunityhr;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

import org.bson.Document;

public class TriUnityHR extends Application {

    public static void main(String[] args) {
        String uri = "mongodb+srv://papu1:K1Xh09m8LMftgu0p@firstcluster.dxjcmk2.mongodb.net/";
        MongoClientURI clienteURI = new MongoClientURI(uri);
        /*MongoClient cliente = new MongoClient(clienteURI);

        MongoDatabase mongoDB = cliente.getDatabase("MongoDB");
        MongoCollection<Document> collection = mongoDB.getCollection("prueba");*/

        Document doc = new Document("nombre","Papu1");
        //collection.insertOne(doc);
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