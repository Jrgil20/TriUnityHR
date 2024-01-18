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
import triunityhr.model.Gerente;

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
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.HorarioLaboral;
import triunityhr.model.Permiso;
import triunityhr.model.Salario;
import triunityhr.BaseDeDatos;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR extends Application {

    private static BaseDeDatos dataBase = new BaseDeDatos("localhost", "test", "root", "", 3306);
    public static Empresa empresa = new Empresa(12345, "Empresa 1", "Calle 1");

    public static void main(String[] args) throws SQLException {

        ////////////////////////// prueba de
        ////////////////////////// BD///////////////////////////////////////////////////

        String nombre = "Juan";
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
        String iDdeEmpleado = "54764";
        ArrayList<String> experienciaLaboral = new ArrayList<String>();
        experienciaLaboral.add("exp 1");
        experienciaLaboral.add("exp 2");
        String fechaDeContratacion = "25/12/2023";
        Set<Contrato> contratos = new HashSet<>();
        ArrayList<String> habilidades = new ArrayList<String>();
        habilidades.add("habilidad 1");
        habilidades.add("habilidad 2");
        String departamento = "123456";
        // aun no se define que es beneficios
        ArrayList<String> beneficios = new ArrayList<String>();
        beneficios.add("beneficio 1");
        beneficios.add("beneficio 2");
        // aun no se define que es reconocimiento
        ArrayList<String> reconocimientos = new ArrayList<String>();
        reconocimientos.add("reconocimiento 1");
        reconocimientos.add("reconocimiento 2");
        String puesto = "Jefe de Recursos Humanos";

        ////////////////////////// fin prueba de
        ////////////////////////// BD///////////////////////////////////////////////////

        /*
         * if (dataBase.existeDatoEnTabla("Empleados", "Identificacion",
         * Integer.toString(Identificacion))) {
         * System.out.
         * println("El Empleado con los datos dados ya existe en la base de datos");
         * } else {
         * 
         * // prueba empleado
         * dataBase.darAltaEmpleado(nombre, Integer.toString(edad), sexo, Nacionalidad,
         * Integer.toString(Identificacion), direccion, telefono, correo, estadoCivil,
         * escolaridad, profesion, iDdeEmpleado, experienciaLaboral,
         * fechaDeContratacion, contratos, habilidades, departamento, beneficios,
         * reconocimientos, puesto);
         * }
         * 
         * //prueba contrato
         * Date fechaActual = new Date();
         * Calendar calendar = Calendar.getInstance();
         * calendar.set(Calendar.YEAR, 2025);
         * calendar.set(Calendar.MONTH, Calendar.JANUARY);
         * calendar.set(Calendar.DAY_OF_MONTH, 14);
         * Date fechaFinal = calendar.getTime();
         * 
         * //prueba bono
         * Bono bono = dataBase.obtenerBono(iDdeEmpleado, "'Bono 1'");
         * if(bono != null)
         * System.out.
         * println("El empleado con la identificacion 11111 tiene un bono de $"+bono.
         * getMonto());
         * if(!dataBase.existeDatoEnTabla("Bonos","ID_Empleado",iDdeEmpleado) &&
         * !dataBase.existeDatoEnTabla("Bonos","Nombre","'Bono 1'")){
         * dataBase.darAltaBono(iDdeEmpleado, "Bono 1", 1234, "1/14/2024", false);
         * bono = dataBase.obtenerBono(iDdeEmpleado, "'Bono 1'");
         * }
         * else{
         * System.out.
         * println("El bono con los datos dados ya existe en la base de datos");
         * }
         * 
         * //prueba deduccion
         * Deduccion deduccion = dataBase.obtenerDeduccion(iDdeEmpleado,
         * "'Deduccion 1'");
         * if(deduccion != null)
         * System.out.
         * println("El empleado con la identificacion 11111 tiene una deduccion de %"
         * +deduccion.getPorcentaje());
         * if(!dataBase.existeDatoEnTabla("Deducciones","ID_Empleado",iDdeEmpleado) &&
         * !dataBase.existeDatoEnTabla("Deducciones","Nombre","'Deduccion 1'")){
         * dataBase.darAltaDeduccion(iDdeEmpleado, "Deduccion 1", "tipo 1", 10, 4);
         * deduccion = dataBase.obtenerDeduccion(iDdeEmpleado, "'Deduccion 1'");
         * }
         * else{
         * System.out.
         * println("El deduccion con los datos dados ya existe en la base de datos");
         * }
         * 
         * 
         * //prueba salario
         * Salario salario = dataBase.obtenerSalario("'11111'");
         * if(salario != null){
         * salario.setBonos(new HashSet<>());
         * salario.getBonos().add(bono);
         * salario.setDeducciones(new HashSet<>());
         * salario.getDeducciones().add(deduccion);
         * }
         * if(salario != null)
         * System.out.
         * println("El empleado con la identificacion 11111 tiene un salario base de "
         * +salario.getSalarioBase());
         * if(!dataBase.existeDatoEnTabla("Salarios","ID_Empleado",iDdeEmpleado))
         * dataBase.darAltaSalario(iDdeEmpleado, 0, null,null,0);
         * else{
         * String nombresBonos = salario.getBonos().stream()
         * .map(Bono::getNombre)
         * .collect(Collectors.joining(", "));
         * dataBase.modificarSalario("Bonificaciones", iDdeEmpleado, nombresBonos);
         * String nombresDeducciones = salario.getDeducciones().stream()
         * .map(Deduccion::getNombre)
         * .collect(Collectors.joining(", "));
         * dataBase.modificarSalario("Deducciones", iDdeEmpleado, nombresDeducciones);
         * }
         * 
         * //prueba horario laboral
         * Time inicioJornada = Time.valueOf("09:00:00");
         * Time finJornada = Time.valueOf("16:00:00");
         * Time salidaJornada = Time.valueOf("15:00:00");
         * Time finDescanso = Time.valueOf("14:00:00");
         * 
         * // Crear el objeto HorarioLaboral
         * HorarioLaboral horario = new HorarioLaboral(inicioJornada, finJornada,
         * salidaJornada, finDescanso, 10);
         * 
         * if(!dataBase.existeDatoEnTabla("Horarios_Laborales","ID_Empleado",
         * iDdeEmpleado) &&
         * !dataBase.existeDatoEnTabla("Horarios_Laborales","Inicio","'"+inicioJornada.
         * toString()+"'") &&
         * !dataBase.existeDatoEnTabla("Horarios_Laborales","Fin","'"+finJornada.
         * toString()+"'") &&
         * !dataBase.existeDatoEnTabla("Horarios_Laborales","Entrada","'"+salidaJornada.
         * toString()+"'") &&
         * !dataBase.existeDatoEnTabla("Horarios_Laborales","Salida","'"+finDescanso.
         * toString()+"'")){
         * dataBase.darAltaHorarioLaboral(iDdeEmpleado, horario.getInicio(),
         * horario.getFin(), horario.getEntrada(), horario.getSalida(),
         * horario.getHorasExtra());
         * }
         * else{
         * System.out.
         * println("El horario con los datos dados ya existe en la base de datos");
         * }
         * 
         * //Prueba contrato
         * dataBase.darBajaDeUnaTabla("Contratos", "Tipo_Contrato", "'tipo x'");
         * Contrato contrato = new Contrato("123456", "tipo x", fechaActual, fechaFinal,
         * dataBase.obtenerSalario(iDdeEmpleado), 5, horario);
         * contratos.add(contrato);
         * if(!dataBase.existeDatoEnTabla("Contratos","ID_Contrato",contrato.
         * getIdContrato()))
         * dataBase.darAltaContrato(contrato.getIdContrato(),
         * contrato.getTipoContrato(), contrato.getFechaDeInicio(),
         * contrato.getFechaFinal(), iDdeEmpleado, contrato.getTiempoLibre());
         * else{
         * System.out.
         * println("El contrato con los datos dados ya existe en la base de datos");
         * }
         * 
         * 
         * 
         * 
         * // dataBase.ordenarTabla("Empleados","Nombre","ASC");
         * // dataBase.agruparTabla("Profesion", "Profesion", "Empleados");
         * // dataBase.modificarEmpleado(Integer.toString(Identificacion));
         * // dataBase.darBajaEnUnaTabla("Empleados","Identificacion",Integer.toString(
         * Identificacion));
         */

        /*
         * // Ruta del archivo de salida
         * String outputFile = ".\\export.sql";
         * // Nombre de la base de datos
         * String databaseName = "test";
         * // Usuario de la base de datos
         * String username = "root";
         * // Contraseña de la base de datos
         * String password = "admin";
         * // Comando para ejecutar mysqldump
         * String command = "mysqldump -u " + username + " -p" + password + " " +
         * databaseName + " > " + outputFile;
         * 
         * try {
         * // Ejecutar el comando usando el proceso de tiempo de ejecución
         * Runtime.getRuntime().exec(new String[] { "cmd.exe", "/c", command });
         * System.out.println("Base de datos exportada exitosamente");
         * } catch (IOException e) {
         * e.printStackTrace();
         * }
         * 
         */

        // dataBase.ejecutarArchivoSQL(".\\test.sql");

        /*
         * String[] contactos = {"0414-1234567", "0414-7654321"};
         * Departamento departamentoPadre = new Departamento("Dep. 1", null, "123456",
         * contactos, null);
         * Departamento departamentoHijo = new Departamento("Dep. 2", departamentoPadre,
         * "123456", contactos, null);
         * 
         * dataBase.darAltaDepartamento(departamentoPadre.getNombreDepartamento(),
         * null,
         * departamentoPadre.getIdDepartamento(),
         * departamentoPadre.getContacto(), "11111",
         * null);
         * 
         * dataBase.darAltaDepartamento(departamentoHijo.getNombreDepartamento(),
         * departamentoHijo.getDependeDe().getNombreDepartamento(),
         * departamentoHijo.getIdDepartamento(),
         * departamentoHijo.getContacto(), "",
         * "22222");
         */

        /*
         * Permiso permiso1 = new Permiso("Permiso 1", "11111");
         * Permiso permiso2 = new Permiso("Permiso 2", "11111");
         * 
         * dataBase.darAltaPermiso(permiso1.getNombre(), permiso1.getIdentificador());
         * dataBase.darAltaPermiso(permiso2.getNombre(), permiso2.getIdentificador());
         * 
         */

        /*
         * Departamento departamento = dataBase.obtenerDepartamento("'123456'");
         * if(!empresa.getListaDepartamentos().isEmpty())
         * empresa.getListaDepartamentos().iterator().next().agregarEmpleado(dataBase.
         * obtenerEmpleado("'11111'"));
         * 
         * Empresa empresa2 = empresa;
         * //dataBase.darAltaGerente(dataBase.obtenerEmpleado("'11111'").getIDdeEmpleado
         * (), "Dep. 1", null);
         * empresa2.setListaDepartamentos(new HashSet<>());
         * empresa2.getListaDepartamentos().add(departamento);
         * Gerente gerente = dataBase.obtenerGerente("'11111'");
         * 
         * //dataBase.darAltaEmpresa(empresa2.getNombre(), empresa2.getDireccion(),
         * String.valueOf(empresa2.getId()), empresa2.getListaDepartamentos());
         * Empresa empresa3 = dataBase.obtenerEmpresa(String.valueOf(empresa2.getId()));
         * 
         */

        // cambiar la ruta
        // dataBase.ejecutarArchivoSQL("C:\\Users\\iihpub\\TriUnityHR\\test.sql");
        // dataBase.eliminarBackupBaseDeDatos("C:\\Users\\iihpub\\TriUnityHR\\test.sql");
        // dataBase.crearBackupBaseDeDatos("test", "root", "admin");
        dataBase.darAltaEmpleado(nombre, Integer.toString(edad), sexo, Nacionalidad,
                Integer.toString(Identificacion), direccion, telefono, correo, estadoCivil,
                escolaridad, profesion, iDdeEmpleado, experienciaLaboral,
                fechaDeContratacion, contratos, habilidades, departamento, beneficios,
                reconocimientos, puesto);

        empresa.setListaDepartamentos(dataBase.obtenerTodosLosDepartamentos("'12345'"));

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