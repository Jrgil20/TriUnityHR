package triunityhr;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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

    public static void main(String[] args) throws SQLException {
        try {
            connection = getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }    
        System.out.println("Driver cargado correctamente: " + connection);

        //valores de prueba
        String nombre = "Joel";
        String apellido = "Miller";
        String cedula = "33333333";

        String query = "SELECT COUNT(*) AS total FROM datos WHERE Cedula = ?";
        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, cedula);
        ResultSet rs = stmt.executeQuery();

        //valida si el usuario existe
        if(rs.next()){
            int total = rs.getInt("total");
            if(total > 0){
                System.out.println("El usuario ya existe");
            }else{
                System.out.println("El usuario no existe, se agregara al usuario");
                query = "INSERT INTO datos (Nombre, Apellido, Cedula) VALUES (?, ?, ?)";
                stmt = connection.prepareStatement(query);
                stmt.setString(1, nombre);
                stmt.setString(2, apellido);
                stmt.setString(3, cedula);
                stmt.executeUpdate();
            }
        }

        launch(args);
    }

    public static Connection getConnection() throws SQLException{
        Connection conn = null;
        String host = "localhost";
        String user = "root";
        String password = "admin";
        String db = "test";
        int port = 3306;

        try {
            Class.forName("org.mariadb.jdbc.Driver");
            String url = String.format("jdbc:mariadb://%s:%d/%s", host, port, db);
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database.");
        } catch (ClassNotFoundException e) {
            System.out.println("MariaDB JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed.");
            e.printStackTrace();
        }
        return conn;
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