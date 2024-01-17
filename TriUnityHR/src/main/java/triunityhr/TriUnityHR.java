package triunityhr;

import java.sql.SQLException;
import java.sql.Time;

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

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import triunityhr.model.Bono;
import triunityhr.model.Contrato;
import triunityhr.model.Deduccion;
import triunityhr.model.Empleado;
import triunityhr.model.HorarioLaboral;
import triunityhr.model.Salario;
import triunityhr.BaseDeDatos;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    private static BaseDeDatos dataBase = new BaseDeDatos("localhost", "test", "root", "admin", 3306);
    public static Empresa empresa = new Empresa();
    public static void main(String[] args) throws SQLException {        

        ////////////////////////// prueba de
        ////////////////////////// BD///////////////////////////////////////////////////

        // dataBase.ordenarTabla("Empleados","Nombre","ASC");
        // dataBase.agruparTabla("Profesion", "Profesion", "Empleados");
        // dataBase.modificarEmpleado(Integer.toString(Identificacion));
        // dataBase.darBajaEnUnaTabla("Empleados","Identificacion",Integer.toString(Identificacion));

        // Ruta del archivo de salida
        String outputFile = ".\\export.sql";
        // Nombre de la base de datos
        String databaseName = "test";
        // Usuario de la base de datos
        String username = "root";
        // Contraseña de la base de datos
        String password = "admin";
        // Comando para ejecutar mysqldump
        String command = "mysqldump -u " + username + " -p" + password + " " + databaseName + " > " + outputFile;

        try {
            // Ejecutar el comando usando el proceso de tiempo de ejecución
            Runtime.getRuntime().exec(new String[] { "cmd.exe", "/c", command });
            System.out.println("Base de datos exportada exitosamente");
        } catch (IOException e) {
            e.printStackTrace();
        }

        empresa.getListaDepartamentos().iterator().next().agregarEmpleado(dataBase.obtenerEmpleado("'11111'"));

        ////////////////////////// fin prueba de
        ////////////////////////// BD///////////////////////////////////////////////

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