package triunityhr.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import triunityhr.TriUnityHR;
import triunityhr.model.Contrato;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;
import javafx.scene.Node;

public class controlPanelAgregarEmpleado implements Initializable {

    private Empleado empleado;

    @FXML
    private TextField fieldIdentificacion;
    @FXML
    private TextField fieldNombre;
    @FXML
    private Spinner<Integer> fieldEdad;
    @FXML
    private ComboBox<String> fieldSexo;
    @FXML
    private TextArea fieldDireccion;
    @FXML
    private TextField fieldCorreo;
    @FXML
    private ComboBox<String> fieldEdoCivil;
    @FXML
    private TextField fieldNacionalidad;
    @FXML
    private TextField fieldProfesion;
    @FXML
    private Button botonAgregarVentanaEmergente;
    @FXML
    private TextField fieldTelefono;
    @FXML
    private ComboBox<String> fieldEscolaridad;
    @FXML
    private TextField fieldPuesto;
    @FXML
    private TextField fieldIdEmpleado;
    @FXML
    private ComboBox<String> fieldDepartamento;
    @FXML
    private ComboBox<String> fieldEstadoContratacion;

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
        escribirDatosEmpleado(empleado);
    }

    /**
     * Lee los datos de los campos de texto y los guarda en un objeto de tipo
     * Empleado
     * 
     * @return Empleado
     */
    public Empleado leerDatosEmpleado() {
        String nombreAux = fieldNombre.getText();
        int edadAux = fieldEdad.getValue();
        char sexoAux = fieldSexo.getValue().charAt(0);
        String nacionalidadAux = fieldNacionalidad.getText();
        int identificacionAux = Integer.parseInt(fieldIdentificacion.getText());
        String direccionAux = fieldDireccion.getText();
        String telefonoAux = fieldTelefono.getText();
        String correoAux = fieldCorreo.getText();
        String estadoCivilAux = fieldEdoCivil.getValue();
        String escolaridadAux = fieldEscolaridad.getValue();
        String profesionAux = fieldProfesion.getText();
        String idEmpleadoAux = fieldIdEmpleado.getText();
        ArrayList<String> experienciaLaboralAux = new ArrayList<>();
        String departamentoAux = fieldDepartamento.getValue();
        String estadoContratacionAux = fieldEstadoContratacion.getValue();

        String fechaContratacionAux = null;
        ArrayList<String> habilidadesAux = new ArrayList<>();
        String puestoAux = fieldPuesto.getText();
        ArrayList<String> beneficiosAux = new ArrayList<>();
        ArrayList<String> reconocimientosAux = new ArrayList<>();

        return new Empleado(nombreAux, edadAux, sexoAux, nacionalidadAux, identificacionAux, direccionAux,
                telefonoAux, correoAux, estadoCivilAux, escolaridadAux, profesionAux, idEmpleadoAux,
                experienciaLaboralAux, fechaContratacionAux, habilidadesAux, departamentoAux, beneficiosAux,
                reconocimientosAux, puestoAux, estadoContratacionAux);
    }

    /**
     * Escribe los datos de un objeto de tipo Empleado en los campos de texto
     * 
     * @param empleado
     */
    public void escribirDatosEmpleado(Empleado empleado) {
        fieldNombre.setText(empleado.getNombre());
        fieldEdad.getValueFactory().setValue(empleado.getEdad());
        fieldSexo.setValue(String.valueOf(empleado.getSexo()));
        fieldNacionalidad.setText(empleado.getNacionalidad());
        fieldIdentificacion.setText(String.valueOf(empleado.getIdentificacion()));
        fieldDireccion.setText(empleado.getDireccion());
        fieldTelefono.setText(empleado.getTelefono());
        fieldCorreo.setText(empleado.getCorreo());
        fieldEdoCivil.setValue(empleado.getEstadoCivil());
        fieldEscolaridad.setValue(empleado.getEscolaridad());
        fieldProfesion.setText(empleado.getProfesion());
        fieldIdEmpleado.setText(empleado.getIDdeEmpleado());
        fieldPuesto.setText(empleado.getPuesto());
        fieldDepartamento.setValue(empleado.getDepartamento());
        fieldEstadoContratacion.setValue(empleado.getEstadoContratacion());
        // Aquí puedes agregar lógica para llenar los campos de lista y conjunto
    }

    /**
     * Verifica que los campos no estén vacíos
     */
    public void verificarCampos() {
        StringBuilder camposIncorrectos = new StringBuilder();

        if (fieldIdentificacion.getText().isEmpty())
            camposIncorrectos.append("Identificacion\n");
        if (fieldNombre.getText().isEmpty())
            camposIncorrectos.append("Nombre\n");
        if (fieldEdad.getValue() == null || fieldEdad.getValue() <= 0)
            camposIncorrectos.append("Edad\n");
        if (fieldSexo.getValue() == null || fieldSexo.getValue().isEmpty())
            camposIncorrectos.append("Sexo\n");
        if (fieldDireccion.getText().isEmpty())
            camposIncorrectos.append("Direccion\n");
        if (fieldCorreo.getText().isEmpty())
            camposIncorrectos.append("Correo\n");
        if (fieldEdoCivil.getValue() == null || fieldEdoCivil.getValue().isEmpty())
            camposIncorrectos.append("Estado Civil\n");
        if (fieldNacionalidad.getText().isEmpty())
            camposIncorrectos.append("Nacionalidad\n");
        if (fieldProfesion.getText().isEmpty())
            camposIncorrectos.append("Profesion\n");
        if (fieldTelefono.getText().isEmpty())
            camposIncorrectos.append("Telefono\n");
        if (fieldEscolaridad.getValue() == null || fieldEscolaridad.getValue().isEmpty())
            camposIncorrectos.append("Escolaridad\n");
        if (fieldPuesto.getText().isEmpty())
            camposIncorrectos.append("Puesto\n");
        if (fieldIdEmpleado.getText().isEmpty())
            camposIncorrectos.append("ID Empleado\n");
        if (fieldDepartamento.getValue() == null || fieldDepartamento.getValue().isEmpty())
            camposIncorrectos.append("Departamento\n");
        if (fieldEstadoContratacion.getValue() == null || fieldEstadoContratacion.getValue().isEmpty())
            camposIncorrectos.append("Estado de Contratacion\n");

        if (!camposIncorrectos.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Campos Incorrectos");
            alert.setHeaderText("Por favor, corrija los siguientes campos:");
            alert.setContentText(camposIncorrectos.toString());
            alert.showAndWait();
        }
    }

    private void initializeComboBoxDepartamentos() {
        Set<Departamento> listaDepartamentos = TriUnityHR.empresa.getListaDepartamentos();
        Set<String> listaNombresDepartamentos = new HashSet<>();
        for (Departamento departamento : listaDepartamentos) {
            listaNombresDepartamentos.add(departamento.getNombreDepartamento());
        }
        fieldDepartamento.getItems().setAll(listaNombresDepartamentos);
    }

    public void modificarEmpleado(Empleado empleado) {
        Empleado empleadoAux = leerDatosEmpleado();

        empleado.setNombre(empleadoAux.getNombre());
        empleado.setEdad(empleadoAux.getEdad());
        empleado.setSexo(empleadoAux.getSexo());
        empleado.setNacionalidad(empleadoAux.getNacionalidad());
        empleado.setIdentificacion(empleadoAux.getIdentificacion());
        empleado.setDireccion(empleadoAux.getDireccion());
        empleado.setTelefono(empleadoAux.getTelefono());
        empleado.setCorreo(empleadoAux.getCorreo());
        empleado.setEstadoCivil(empleadoAux.getEstadoCivil());
        empleado.setEscolaridad(empleadoAux.getEscolaridad());
        empleado.setProfesion(empleadoAux.getProfesion());
        empleado.setIDdeEmpleado(empleadoAux.getIDdeEmpleado());
        empleado.setPuesto(empleadoAux.getPuesto());
        empleado.setEstadoContratacion(empleadoAux.getEstadoContratacion());
    }

    @FXML
    public void handleAddButtonAction(ActionEvent event) {
        // si empleado es null, entonces se va a agregar un empleado nuevo
        // si empleado no es null, entonces se va a modificar un empleado existente
        verificarCampos();
        if (empleado != null) {
            modificarEmpleado(empleado);
        } else {
            Empleado empleadoAux = leerDatosEmpleado();
            String departamentoEmpleado = empleadoAux.getDepartamento();
            Departamento departamento = TriUnityHR.empresa.buscarDepartamento(departamentoEmpleado);
            departamento.agregarEmpleado(empleadoAux);
        }
        // Cerrar esta ventana
        ((Stage) ((Node) (event.getSource())).getScene().getWindow()).close();

        // Aquí se agrega la lógica para agregar el empleado a la base de datos
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeComboBoxDepartamentos();
        // Asegurarse de que solo se puedan ingresar números enteros en el TextField
        fieldIdentificacion.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                fieldIdentificacion.setText(newValue.replaceAll("[^\\d]", ""));
            }
        });
    }
}
