package triunityhr.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import triunityhr.model.*;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.sql.Time;
import java.util.*;

public class GestionRH implements Employee, Initializable {

    @FXML
    private Button botonAgregarVentanaEmergente;

    @FXML
    private TableView<Empleado> tabla;
    @FXML
    private TableColumn<Empleado, String> columnaNombre;
    @FXML
    private TableColumn<Empleado, String> columnaCargo;
    @FXML
    private TableColumn<Empleado, Integer> columnaCedula;

    private Departamento elegirDepartamento(Empresa empresa, String idDepartamento) {
        // Recorrer todos los departamentos
        for (Departamento departamento : empresa.getListaDepartamentos()) {
            // Verificar si el id del departamento coincide
            if (departamento.getIdDepartamento().equals(idDepartamento)) {
                return departamento; // Retornar el departamento encontrado
            }
        }
        return null; // Retornar null si no se encuentra el departamento
    }

    // Agregar un empleado a un departamento

    public void AgregarEmpleado(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        // este metodo puede que reciba los valores en la vista y sean pasados como
        // parametros
        // Crear un nuevo empleado
        Empleado empleado = null;
        try {
            // Asignar los valores correspondientes
            String nombreAux = null;
            int edadAux = 0;
            char sexoAux = 'N';
            String nacionalidadAux = null;
            int identificacionAux = 0;
            String direccionAux = null;
            String telefonoAux = null;
            String correoAux = null;
            String estadoCivilAux = null;
            String escolaridadAux = null;
            String profesionAux = null;
            String idEmpleadoAux = null;
            ArrayList<String> experienciaLaboralAux = new ArrayList<>();
            String fechaContratacionAux = null;
            Set<Contrato> contratosAux = new HashSet<>();
            ArrayList<String> habilidadesAux = new ArrayList<>();
            ArrayList<String> beneficiosAux = new ArrayList<>();
            ArrayList<String> reconocimientosAux = new ArrayList<>();
            String puestoAux = null;

            // Crear un nuevo empleado
            empleado = new Empleado(nombreAux, edadAux, sexoAux, nacionalidadAux, identificacionAux, direccionAux,
                    telefonoAux, correoAux, estadoCivilAux, escolaridadAux, profesionAux, idEmpleadoAux,
                    experienciaLaboralAux, fechaContratacionAux, contratosAux, habilidadesAux, puestoAux,
                    beneficiosAux, reconocimientosAux, puestoAux);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear el empleado"); // Lanzar una excepción en caso de error
        }

        // Agregar el empleado al departamento
        departamento.agregarEmpleado(empleado);

        // Crear un nuevo evento
        String nombreEvent = "Incorporación de " + empleado.getNombre();
        Time horaInicioEvent = null;
        Time horaCierre = null;
        Empleado encargado = null;
        Date fecha = null;
        String lugar = null;
        Evento eventIncorporacionDeEmpleado = null;
        try {
            horaInicioEvent = Time.valueOf("09:00:00"); // Inicio a las 9 am
            horaCierre = Time.valueOf("17:00:00"); // Cierre a las 5 pm
            encargado = null; // Asignar el valor correspondiente
            fecha = null; // Asignar el valor correspondiente
            lugar = null; // Asignar el valor correspondiente
            eventIncorporacionDeEmpleado = new Evento(nombreEvent, horaInicioEvent, horaCierre, encargado, fecha,
                    lugar);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear el evento"); // Lanzar una excepción en caso de error
        }
    }

    public void DespedirEmpleado(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Crear un nuevo evento
        String nombreEvent = ("Despido de " + empleado.getNombre());
        Time horaInicioEvent = null;
        Time horaCierre = null;
        Empleado encargado = null;
        Date fecha = null;
        String lugar = null;
        Evento eventDespidoDeEmpleado = null;
        try {
            horaInicioEvent = Time.valueOf("09:00:00"); // Inicio a las 9 am
            horaCierre = Time.valueOf("09:15:00"); // Cierre a las 5 pm
            encargado = null; // Asignar el valor correspondiente
            fecha = null; // Asignar el valor correspondiente
            lugar = null; // Asignar el valor correspondiente
            eventDespidoDeEmpleado = new Evento(nombreEvent, horaInicioEvent, horaCierre, encargado, fecha, lugar);
        } catch (Exception e) {
            // Manejar la excepción
        }
    }

    // modificar datos del empleado

    public void CambiarEmpleadoDeDepartamento(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo departamento de la empresa
        Departamento nuevoDepartamento = elegirDepartamento(empresa, idDepartamento);

        // Cambiar el empleado de departamento
        departamento.eliminarEmpleado(empleado);
        nuevoDepartamento.agregarEmpleado(empleado);

    }

    public void CambiarEmpleadoDePuesto(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo puesto para el empleado
        String nuevoPuesto = null; // Asignar el valor correspondiente
        empleado.setPuesto(nuevoPuesto);

    }

    public void CambiarEmpleadoDeHorario(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo horario para el empleado
        String nuevoHorario = null; // Asignar el valor correspondiente
    }

    public void CambiarEmpleadoDeSalario(Empresa empresa, String idDepartamento) {
        // Elegir un departamento de la empresa
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);

        // Elegir un empleado del departamento
        String idEmpleado = null; // Asignar el valor correspondiente
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);

        // Elegir un nuevo salario para el empleado
        double nuevoSalario = 0; // Asignar el valor correspondiente
    }

    // Beneficios y Deducciones

    public void AgregarBeneficio(Empleado empleado, String beneficio) {
        // Elegir un beneficio para el empleado
        empleado.agregarBeneficio(beneficio);
    }

    public void EliminarBeneficio(Empleado empleado, String beneficio) {
        // Elegir un beneficio para el empleado
        empleado.eliminarBeneficio(beneficio);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // Crea la lista de empleados
        ObservableList<Empleado> datos = FXCollections.observableArrayList();

        // Enlaza las columnas con los atributos de la clase Empleado
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaCargo.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("iDdeEmpleado"));

        // Enlaza la TableView a la lista

        // Crea el empleado
        String nombre = "John Doe";
        int edad = 30;
        char sexo = 'M';
        String nacionalidad = "USA";
        int identificacion = 123456789;
        String direccion = "123 Main St";
        String telefono = "555-1234";
        String correo = "john.doe@example.com";
        String estadoCivil = "Soltero";
        String escolaridad = "Universidad";
        String profesion = "Ingeniero";
        String iDdeEmpleado = "E001";
        ArrayList<String> experienciaLaboral = new ArrayList<>();
        String fechaDeContratacion = "2022-01-01";
        Set<Contrato> contratos = new HashSet<>();
        ArrayList<String> habilidades = new ArrayList<>();
        String departamento = "Ventas";
        ArrayList<String> beneficios = new ArrayList<>();
        ArrayList<String> reconocimientos = new ArrayList<>();
        String puesto = "Vendedor";

        Empleado empleado = new Empleado(nombre, edad, sexo, nacionalidad, identificacion, direccion, telefono, correo,
                estadoCivil, escolaridad, profesion, iDdeEmpleado, experienciaLaboral, fechaDeContratacion,
                contratos, habilidades, departamento, beneficios, reconocimientos, puesto);

        // Agrega el empleado a la lista
        datos.add(empleado);
        tabla.setItems(datos);
    }

    @FXML
    public void handleAddButtonAction(javafx.event.ActionEvent actionEvent) throws IOException {
        try {
            Stage stage = new Stage();
            Parent root = FXMLLoader
                    .load(Objects.requireNonNull(getClass().getResource("/view/panelAgregarEmpleado.fxml")));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
