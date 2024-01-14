package triunityhr;

import java.sql.Connection;
//import java.sql.DatabaseMetaData;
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
import triunityhr.model.Contrato;
import triunityhr.model.Empleado;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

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

        crearDB("hola_como_estas");
        crearTabla("tabla_1");
        

        if(existeUsuario(Integer.toString(Identificacion))){
            System.out.println("El usuario con los datos dados ya existe en la base de datos");
        }
        else{
            darAltaUsuario(nombre, Integer.toString(edad), sexo, Nacionalidad, Integer.toString(Identificacion), direccion, telefono, correo, estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion, contratos, habilidades, departamento, beneficios, reconocimientos, puesto);
        }
        //ordenarTabla("ASC");
        //agruparTabla("Profesion");
        //modificarUsuario(Integer.toString(Identificacion));
        //darBajaDeUsuario(Integer.toString(Identificacion));
        Empleado empleado = obtenerEmpleado("12345678");
        System.out.println("El nombre de este empleado es: "+empleado.getNombre());

        //////////////////////////fin prueba de BD///////////////////////////////////////////////
        
        launch(args);
    }

    ////////////////////////METODOS RELATIVOS A LA BD////////////////////////////////////////////

    public static ArrayList<String> stringToArrayList(String joinedString){
        String[] splitArray = joinedString.split(",");
        ArrayList<String> splitList = new ArrayList<>(Arrays.asList(splitArray));
        return splitList;
    }

    public static Empleado obtenerEmpleado(String Identificacion){


        if(!existeUsuario(Identificacion)){
            System.out.print("Error, el usuario con identificacion "+Identificacion+" no existe");
            return null;
        }        

        Empleado empleado = new Empleado();
        
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM datos WHERE Identificacion = "+Identificacion);

            while (rs.next()) {                
                ArrayList<String> lista = new ArrayList<>();
                Set<Contrato> contratos = null; //falta crear una lectura de objeto de tablas especifica para contratos
                String joinedString;

                empleado.setNombre(rs.getString("Nombre"));
                empleado.setEdad(Integer.parseInt(rs.getString("Edad")));
                empleado.setSexo(rs.getString("Sexo").charAt(0));
                empleado.setNacionalidad(rs.getString("Nacionalidad"));
                empleado.setIdentificacion(Integer.parseInt(rs.getString("Identificacion")));
                empleado.setDireccion(rs.getString("Direccion"));
                empleado.setTelefono(rs.getString("Telefono"));
                empleado.setCorreo(rs.getString("Correo"));
                empleado.setEstadoCivil(rs.getString("Estado_civil"));
                empleado.setEscolaridad(rs.getString("Escolaridad"));
                empleado.setProfesion(rs.getString("Profesion"));
                empleado.setIDdeEmpleado(rs.getString("ID_Empleado"));
                joinedString = rs.getString("ExperienciaLaboral");
                lista = stringToArrayList(joinedString);
                empleado.setExperienciaLaboral(lista);                
                empleado.setFechaDeContratacion(rs.getString("Fecha"));

                /*joinedString = rs.getString("contratos");
                lista = stringToArrayList(joinedString);*/
                empleado.setContratos(contratos);

                joinedString = rs.getString("Habilidades");
                lista = stringToArrayList(joinedString);
                empleado.setHabilidades(lista);
                empleado.setDepartamento(rs.getString("Departamento"));
                joinedString = rs.getString("Beneficios");
                lista = stringToArrayList(joinedString);
                empleado.setBeneficios(lista);
                joinedString = rs.getString("Reconocimientos");
                lista = stringToArrayList(joinedString);
                empleado.setReconocimientos(lista);
                empleado.setPuesto(rs.getString("Puesto"));
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener los empleados: " + e.getMessage());
        }

        return empleado;        
    }

    public static boolean databaseExists(String dbName) {


        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW DATABASES");
            while (rs.next()) {
                //Verifica el nombre de todas las bases de datos que existen
                if (rs.getString(1).equals(dbName)) {
                    //Retorna verdadero si al menos una base de datos coincide con el nombre indicado
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar la existencia de la base de datos: " + e.getMessage());
        }
        //Retorna false si ninguna base de datos coincide con el nombre indicado
        return false;
    }

    public static void crearDB(String dbName){    
        
        
        //Verificar si ya existe una base de datos con el nombre indicado
        if (databaseExists(dbName)) {
            System.out.println("La base de datos ya existe");
            return;
        }

        // Establecer la conexión con la base de datos
        try {
            // Crear un objeto Statement para ejecutar sentencias SQL
            Statement stmt = connection.createStatement();
            // Crear la base de datos
            String sql = "CREATE DATABASE " + dbName;
            stmt.executeUpdate(sql);        
            // Mostrar un mensaje de éxito
            System.out.println("Base de datos creada con éxito");
        } catch (SQLException e) {
            // Mostrar un mensaje de error
            System.out.println("Error al crear la base de datos: " + e.getMessage());
        }
    }

    public static void crearTabla(String tableName) {
        try (Statement stmt = connection.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS "+tableName+" (" +
                "Nombre VARCHAR(50), " +
                "Edad INT, " +
                "Sexo CHAR(1), " +
                "Nacionalidad VARCHAR(50), " +
                "Identificacion INT, " +
                "Direccion VARCHAR(150), " +
                "Telefono VARCHAR(50), " +
                "Correo VARCHAR(50), " +
                "Estado_Civil VARCHAR(50), " +
                "Escolaridad VARCHAR(50), " +
                "Profesion VARCHAR(50), " +
                "ID_Empleado TINYTEXT, " +
                "ExperienciaLaboral LONGTEXT, " +
                "Fecha TINYTEXT, " +
                "Contratos LONGTEXT, " +
                "Habilidades LONGTEXT, " +
                "Departamento VARCHAR(50), " +
                "Beneficios LONGTEXT, " +
                "Reconocimientos LONGTEXT, " +
                "Puesto VARCHAR(50)" +
                ")";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla usuarios: " + e.getMessage());
        }
    }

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
        String db = "test";
        String user = "root";
        String password = "admin";
        int port = 3306;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = String.format("jdbc:mysql://%s:%d/%s", host, port, db);
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado a la base de datos.");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver no encontrado.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Conexion fallida.");
            e.printStackTrace();
        }
        return conn;
    }

    public static boolean existeUsuario(String Identificacion){
        //Metodo que valida si un usuario existe o no en una tabla de la BD
        //Los valores que se pasan por los parametros estan de prueba solamente
        boolean res = true;

        try (PreparedStatement stmt = connection.prepareStatement("SELECT COUNT(*) AS total FROM datos WHERE Identificacion = "+Identificacion)) {
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    if (total == 0) {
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

    public static void ordenarTabla(String orderBy){
        //Metodo que sirve para ordenar la tabla según sea conveniente con el parámetro orderBy
        //Este método no ordena la BD de forma permanente, solo devuelve una consulta de la BD en ese orden
        try(PreparedStatement stmt = connection.prepareStatement("SELECT * FROM datos ORDER BY Nombre "+orderBy)){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                // Procesa cada fila aquí.
                //Valores de ejemplo
                System.out.println("Nombre: " + rs.getString("Nombre") + ", Edad: " + rs.getString("Edad"));
                // Agregar más campos según sea necesario...
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Tabla ordenada en "+orderBy+" de manera exitosa");
    }

    public static void agruparTabla(String groupBy){
        //Metodo que sirve para agrupar la tabla según sea conveniente con el parámetro groupBy
        //Devuelve una consulta de la BD agrupando sus datos SIN REPETIDOS
        try(PreparedStatement stmt = connection.prepareStatement("SELECT Profesion FROM datos GROUP BY "+groupBy)){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                // Procesa cada fila aquí.
                //Valores de ejemplo
                System.out.println("Profesion: "+rs.getString("Profesion"));
                // Agregar más campos según sea necesario...
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("Tabla agrupada en "+groupBy+" de manera exitosa");
    }

    public static void darAltaUsuario(String nombre, String edad, 
    char sexo, String Nacionalidad, String Identificacion, 
    String direccion, String telefono, String correo, String estadoCivil, 
    String escolaridad, String profesion, String iDdeEmpleado, 
    ArrayList<String> experienciaLaboral, String fechaDeContratacion, 
    Set<Contrato> contratos, ArrayList<String> habilidades, 
    String departamento, ArrayList<String> beneficios, 
    ArrayList<String> reconocimientos, String puesto){
        //Metodo que sirve para agregar a un usuario a una tabla de la BD
        //Los valores que se pasan por los parametros estan de prueba solamente        
        try (PreparedStatement insertStmt = connection.prepareStatement("INSERT INTO datos (Nombre, Edad, Sexo, Nacionalidad, Identificacion, Direccion, Telefono, Correo, Estado_Civil, Escolaridad, Profesion, ID_Empleado, Experiencia_Laboral, Fecha, Contratos, Habilidades, Departamento, Beneficios, Reconocimientos, Puesto) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)")) {
            String listaOSet;
            insertStmt.setString(1, nombre);
            insertStmt.setString(2, edad);
            insertStmt.setString(3, String.valueOf(sexo));
            insertStmt.setString(4, Nacionalidad);
            insertStmt.setString(5, Identificacion);  
            insertStmt.setString(6, direccion);
            insertStmt.setString(7, telefono);
            insertStmt.setString(8, correo);
            insertStmt.setString(9, estadoCivil);
            insertStmt.setString(10, escolaridad);
            insertStmt.setString(11, profesion);
            insertStmt.setString(12, iDdeEmpleado);
            listaOSet = String.join(",", experienciaLaboral);
            insertStmt.setString(13, listaOSet);
            insertStmt.setString(14, fechaDeContratacion);

            //listaOSet = String.join(",", contratos);
            //falta un metodo toString en la clase Contrato para pasar los objetos Contrato a String
            insertStmt.setString(15, "contrato generico");

            listaOSet = String.join(",", habilidades);
            insertStmt.setString(16, listaOSet);
            insertStmt.setString(17, departamento);
            listaOSet = String.join(",", beneficios);
            insertStmt.setString(18, listaOSet);
            listaOSet = String.join(",", reconocimientos);
            insertStmt.setString(19, listaOSet);
            insertStmt.setString(20, puesto);                                 
            insertStmt.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        System.out.println("Usuario agregado a la base de datos exitosamente");
    }

    public static void modificarUsuario(String Identificacion){
        //Metodo para modificar los datos de un usuario en la tabla de la BD
        //Los datos definidos son para pruebas
        try(PreparedStatement stmt = connection.prepareStatement("UPDATE datos set Nombre = ? WHERE Identificacion = "+Identificacion)){
            stmt.setString(1, "Pepito Grillo");
            stmt.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        System.out.println("Datos modificados exitosamente");
    }

    public static void darBajaDeUsuario(String Identificacion){
        //Metodo para modificar los datos de un usuario en la tabla de la BD
        //Los datos definidos son para pruebas
        try(PreparedStatement stmt = connection.prepareStatement("DELETE FROM datos WHERE Identificacion = "+Identificacion)){            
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
