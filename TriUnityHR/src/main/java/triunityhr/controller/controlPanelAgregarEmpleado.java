package triunityhr.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import triunityhr.model.Contrato;
import triunityhr.model.Empleado;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

public class controlPanelAgregarEmpleado implements Initializable {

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
        ArrayList<String> experienciaLaboralAux = new ArrayList<>(); // Aquí puedes agregar lógica para llenar esta
                                                                     // lista
        String fechaContratacionAux = null; // Aquí puedes agregar lógica para obtener esta fecha
        Set<Contrato> contratosAux = new HashSet<>(); // Aquí puedes agregar lógica para llenar este set
        ArrayList<String> habilidadesAux = new ArrayList<>(); // Aquí puedes agregar lógica para llenar esta lista
        String puestoAux = fieldPuesto.getText();
        ArrayList<String> beneficiosAux = new ArrayList<>(); // Aquí puedes agregar lógica para llenar esta lista
        ArrayList<String> reconocimientosAux = new ArrayList<>(); // Aquí puedes agregar lógica para llenar esta lista

        return new Empleado(nombreAux, edadAux, sexoAux, nacionalidadAux, identificacionAux, direccionAux,
                telefonoAux, correoAux, estadoCivilAux, escolaridadAux, profesionAux, idEmpleadoAux,
                experienciaLaboralAux, fechaContratacionAux, contratosAux, habilidadesAux, puestoAux,
                beneficiosAux, reconocimientosAux, puestoAux);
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

        if (!camposIncorrectos.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Campos Incorrectos");
            alert.setHeaderText("Por favor, corrija los siguientes campos:");
            alert.setContentText(camposIncorrectos.toString());
            alert.showAndWait();
        }
    }

    @FXML
    public void handleAddButtonAction(ActionEvent event) {
        verificarCampos();
        Empleado empleado = leerDatosEmpleado();
        // Aquí se agrega la lógica para agregar el empleado a la base de datos
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
