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
        conectarBD();          

        //valores de prueba para ingresar en la BD
        String nombre = "Mario";
        String apellido = "Bros.";
        String cedula = "22222222";
           
        //////////////////////////prueba de BD///////////////////////////////////////////////////
        if(existeUsuario(nombre, apellido, cedula)){
            System.out.println("El usuario con los datos dados ya existe en la base de datos");
        }
        else{
            darAltaUsuario(nombre, apellido, cedula);
        }
        modificarUsuario(cedula);
        darBajaDeUsuario(cedula);
        //////////////////////////fin prueba de BD///////////////////////////////////////////////
        
        launch(args);
    }

    ////////////////////////METODOS RELATIVOS A LA BD////////////////////////////////////////////

    public static void conectarBD(){
        //Metodo para conectar la base de datos con el programa
        try {
            connection = getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Driver cargado correctamente: " + connection); //Este mensaje solo es una prueba para saber si se conectó o no la bd
    }
    
    public static Connection getConnection() throws SQLException{
        //Metodo que sirve para obtener la conexion con la base de datos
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
            System.out.println("Conectado a la base de datos.");
        } catch (ClassNotFoundException e) {
            System.out.println("MariaDB JDBC Driver no encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Conexion fallida.");
            e.printStackTrace();
        }
        return conn;
    }

    public static boolean existeUsuario(String nombre, String apellido, String cedula){
        //Metodo que valida si un usuario existe o no en una tabla de la BD
        //Los valores que se pasan por los parametros estan de prueba solamente
        boolean res = true;

        try (PreparedStatement stmt = connection.prepareStatement("SELECT COUNT(*) AS total FROM datos WHERE Cedula = ?")) {
            stmt.setString(1, cedula);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    if (total > 0) {
                        //Si existe el usuario retorna verdadero
                        res = true;
                    } else {
                        //Si no existe el usuario retorna falso
                        res = false;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }

    public static void darAltaUsuario(String nombre, String apellido, String cedula){
        //Metodo que sirve para agregar a un usuario a una tabla de la BD
        //Los valores que se pasan por los parametros estan de prueba solamente
        System.out.println("Se agregara al usuario con los siguientes datos:"
                        +"\nNombre: "+nombre
                        +"\nApellido: "+apellido
                        +"\nCedula: "+cedula);
        try (PreparedStatement insertStmt = connection.prepareStatement("INSERT INTO datos (Nombre, Apellido, Cedula) VALUES (?, ?, ?)")) {
            insertStmt.setString(1, nombre);
            insertStmt.setString(2, apellido);
            insertStmt.setString(3, cedula);
            insertStmt.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        System.out.println("Usuario agregado a la base de datos exitosamente");
    }

    public static void modificarUsuario(String cedula){
        //Metodo para modificar los datos de un usuario en la tabla de la BD
        //Los datos definidos son para pruebas
        try(PreparedStatement stmt = connection.prepareStatement("UPDATE datos set Nombre = ?, Apellido = ? WHERE Cedula = "+cedula)){
            stmt.setString(1, "La Vaca");
            stmt.setString(2, "Lola");
            stmt.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    public static void darBajaDeUsuario(String cedula){
        //Metodo para modificar los datos de un usuario en la tabla de la BD
        //Los datos definidos son para pruebas
        try(PreparedStatement stmt = connection.prepareStatement("DELETE FROM datos WHERE Cedula = "+cedula)){            
            stmt.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        System.out.println("Usuario eliminado exitosamente");
    }

    ////////////////////////FIN DE METODOS RELATIVOS A LA BD/////////////////////////////////////////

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