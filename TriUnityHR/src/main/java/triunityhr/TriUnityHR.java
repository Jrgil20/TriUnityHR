package triunityhr;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    private static Connection connection;

    public static void main(String[] args) {
        try {
            connection = getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }    
        System.out.println("Driver cargado correctamente: " + connection);
        launch(args);
    }

    public static Connection getConnection() throws SQLException{
        Connection c;
        String host = "127.0.0.1";
        String user = "root";
        String password = "admin";
        String db = "sys";
        int port = 3306;

        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (Exception e) {
            System.out.println("Error al cargar el driver " + e.getMessage());
        }
        String url = String.format("jdbc:mariadb://%s:%d/%s", host, port, db);
        c = DriverManager.getConnection(url, user, password);
        return c;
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