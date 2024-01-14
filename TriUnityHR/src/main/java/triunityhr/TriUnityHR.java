package triunityhr;

import java.sql.SQLException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;

import triunityhr.model.Contrato;
import triunityhr.model.Empleado;
import triunityhr.BaseDeDatos;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    private static BaseDeDatos dataBase = new BaseDeDatos("localhost","test","root","admin",3306);
    
    public static void main(String[] args) throws SQLException {        

        //valores de prueba para ingresar en la BD
        String nombre = "Luis";
        int edad = 18;
        char sexo = 'M';
        String Nacionalidad = "Venezolano";
        int Identificacion = 34567890;
        String direccion = "Calle 1";
        String telefono = "0414-1234567";
        String correo = "luis@gmail.com";
        String estadoCivil = "Soltero";
        String escolaridad = "Bachiller";
        String profesion = "Ing. Informático";
        String iDdeEmpleado = "11111";
        ArrayList<String> experienciaLaboral = new ArrayList<String>();
        experienciaLaboral.add("exp 1");
        experienciaLaboral.add("exp 2");
        String fechaDeContratacion = "25/12/2023";
        Set<Contrato> contratos = null;
        ArrayList<String> habilidades = new ArrayList<String>();
        habilidades.add("habilidad 1");
        habilidades.add("habilidad 2");
        String departamento = "Recursos humanos";
        // aun no se define que es beneficios
        ArrayList<String> beneficios = new ArrayList<String>();
        beneficios.add("beneficio 1");
        beneficios.add("beneficio 2");
        // aun no se define que es reconocimiento
        ArrayList<String> reconocimientos = new ArrayList<String>();
        reconocimientos.add("reconocimiento 1");
        reconocimientos.add("reconocimiento 2");
        String puesto = "Jefe de Recursos Humanos";
           
        //////////////////////////prueba de BD///////////////////////////////////////////////////

        dataBase.crearTablaEmpleados();
        dataBase.crearTablaContratos();
        //dataBase.crearTabla("Contratos");

        if(dataBase.existeEmpleado(Integer.toString(Identificacion))){
            System.out.println("El Empleado con los datos dados ya existe en la base de datos");
        }
        else{
            dataBase.darAltaEmpleado(nombre, Integer.toString(edad), sexo, Nacionalidad, Integer.toString(Identificacion), direccion, telefono, correo, estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion, contratos, habilidades, departamento, beneficios, reconocimientos, puesto);
        }
        //dataBase.ordenarTabla("Empleados","Nombre","ASC");
        //dataBase.agruparTabla("Profesion", "Profesion", "Empleados");
        //dataBase.modificarEmpleado(Integer.toString(Identificacion));
        //dataBase.darBajaDeEmpleado(Integer.toString(Identificacion));
        Empleado empleado = dataBase.obtenerEmpleado("12345678");
        if(empleado != null)
            System.out.println("El nombre de este empleado es: "+empleado.getNombre()+"\n");

        //////////////////////////fin prueba de BD///////////////////////////////////////////////
        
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
