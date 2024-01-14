package triunityhr.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import triunityhr.TriUnityHR;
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
    private ComboBox comboBoxDepartamentos;

    @FXML
    private TextField fieldCrearDepartamento;
    @FXML
    private Button botonCrearDepartamento;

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
                    experienciaLaboralAux, fechaContratacionAux, habilidadesAux, puestoAux,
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

    private void initializeComboBoxDepartamentos() {
        Set<Departamento> listaDepartamentos = TriUnityHR.empresa.getListaDepartamentos();
        Set<String> listaNombresDepartamentos = new HashSet<>();
        for (Departamento departamento : listaDepartamentos) {
            listaNombresDepartamentos.add(departamento.getNombreDepartamento());
        }
        comboBoxDepartamentos.getItems().setAll(listaNombresDepartamentos);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        // INICIALIZAR COMBOBOX DEPARTAMENTOS
        initializeComboBoxDepartamentos();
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
        handleSelectDepartament(actionEvent);
    }

    private void actualizarTabla() {
        Object objectDepartamentoElegido = comboBoxDepartamentos.getValue();
        if (objectDepartamentoElegido == null) {
            return;
        }
        String departamentoElegido = objectDepartamentoElegido.toString();
        Departamento departamento = TriUnityHR.empresa.buscarDepartamento(departamentoElegido);

        // Mostrar la tabla aqui
        ObservableList<Empleado> datos = FXCollections.observableArrayList();
        // Agrega la lista de empleados a la tabla
        // Enlaza las columnas con los atributos de la clase Empleado
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columnaCargo.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        columnaCedula.setCellValueFactory(new PropertyValueFactory<>("identificacion"));

        if (departamento.getListaEmpleados() != null) {
            datos.setAll(departamento.getListaEmpleados());
        }
        // Agrega el empleado a la lista
        tabla.setItems(datos);
    }

    @FXML
    public void handleSelectDepartament(ActionEvent actionEvent) {
        actualizarTabla();
    }

    public void handleAddDepartementButtonAction(ActionEvent actionEvent) {
        String nombreDepartamento = fieldCrearDepartamento.getText();
        if (nombreDepartamento.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al crear el departamento");
            alert.setContentText("El nombre del departamento no puede estar vacío");
            alert.showAndWait();
            return;
        } else {
            for (Departamento departamento : TriUnityHR.empresa.getListaDepartamentos()) {
                if (departamento.getNombreDepartamento().equals(nombreDepartamento)) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Error al crear el departamento");
                    alert.setContentText("El nombre del departamento ya existe");
                    alert.showAndWait();
                    return;
                }
            }
        }
        Departamento nuevoDepartamento = new Departamento(nombreDepartamento);
        TriUnityHR.empresa.agregarDepartamento(nuevoDepartamento);
        initializeComboBoxDepartamentos();
        fieldCrearDepartamento.setText("");
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText("Departamento creado exitosamente");
        alert.setContentText("El departamento " + nombreDepartamento + " ha sido creado exitosamente");
        alert.showAndWait();
    }

    /*
    * Si el usuario presiona el botón de modificar, se abre una ventana emergente
    * */
    @FXML
    public void handleModifyButtonAction(ActionEvent actionEvent) {
        Empleado empleadoSeleccionado = tabla.getSelectionModel().getSelectedItem();
        if (empleadoSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al modificar el empleado");
            alert.setContentText("No se ha seleccionado ningún empleado");
            alert.showAndWait();
            return;
        }
        try {
            Stage stage = new Stage();
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("/view/panelAgregarEmpleado.fxml"));
            Parent root = loader.load();

            // Obtener el controlador
            controlPanelAgregarEmpleado controlador = loader.getController();
            controlador.setEmpleado(empleadoSeleccionado);

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
        tabla.refresh();
    }

    @FXML
    public void handleDeleteButtonAction(ActionEvent actionEvent) {
        Empleado empleadoSeleccionado = tabla.getSelectionModel().getSelectedItem();
        if (empleadoSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al eliminar el empleado");
            alert.setContentText("No se ha seleccionado ningún empleado");
            alert.showAndWait();
            return;
        } else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmación");
            alert.setHeaderText("¿Está seguro de eliminar el empleado?");
            alert.setContentText("Se eliminará el empleado " + empleadoSeleccionado.getNombre());
            Optional<ButtonType> result = alert.showAndWait();
            if (result.get() == ButtonType.OK) {
                Object objectDepartamentoElegido = comboBoxDepartamentos.getValue();
                if (objectDepartamentoElegido == null) {
                    return;
                }
                String departamentoElegido = objectDepartamentoElegido.toString();
                Departamento departamento = TriUnityHR.empresa.buscarDepartamento(departamentoElegido);
                departamento.eliminarEmpleado(empleadoSeleccionado);
                actualizarTabla();
            }
        }
    }
}
