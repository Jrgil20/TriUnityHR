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
import org.w3c.dom.Text;
import triunityhr.TriUnityHR;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Empresa;
import triunityhr.model.Evaluacion;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.ResourceBundle;
import java.util.Set;

public class TalentManagement implements Employee, Initializable {

    @FXML
    private ComboBox<String> comboBoxDepartamentos;

    @FXML
    private TextField fieldID;
    @FXML
    private TextField fieldPuesto;
    @FXML
    private TextField fieldFechaContratacion;
    @FXML
    private TextField fieldNombre;
    @FXML
    private TextField fieldEdad;
    @FXML
    private TextField fieldGenero;
    @FXML
    private TextField fieldSalario;
    @FXML
    private TextField fieldCorreo;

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

    @Override
    public Empleado buscarEmpleado(Departamento departamento,
            String idEmpleado) {
        for (Empleado empleado : departamento.getListaEmpleados()) {
            // Aquí puedes realizar alguna operación con cada empleado
            if (empleado.getIDdeEmpleado().equals(idEmpleado)) {
                return empleado;
            }
        }
        return null; // Si no se encuentra ningún empleado con el id proporcionado
    }

    private void verRecompensas(Empleado empleado) {
        // Método que consulta cada una de las recompensas y reconocimientos
        // de un empleado

        for (int i = 0; i < empleado.getBeneficios().size(); i++) {
            // Recorre todos los beneficios registrados para un empleado
            empleado.getBeneficios().get(i);
        }
        for (int i = 0; i < empleado.getReconocimientos().size(); i++) {
            // Recorre todos los reconocimientos registrados para un empleado
            empleado.getReconocimientos().get(i);
        }
    }

    private String indicarDatosRecompensa(Empleado empleado) {
        String recompensaOReconocimiento = null; // Asignar el valor correspondiente
        for (int i = 0; i < empleado.getBeneficios().size(); i++) {
            if (empleado.getBeneficios().get(i).equals(recompensaOReconocimiento))
                return null;
        }
        for (int i = 0; i < empleado.getBeneficios().size(); i++) {
            if (empleado.getBeneficios().get(i).equals(recompensaOReconocimiento))
                return null;
        }

        return recompensaOReconocimiento;
    }

    private boolean tieneEvaluaciones(Empleado empleado) {
        // Metodo para obtener una lista de evaluaciones que se le
        // han hecho a un empleado
        ArrayList<Evaluacion> evaluaciones = null; // Asignar un valor conveniente
        ArrayList<Evaluacion> aux = null;
        if (evaluaciones.isEmpty())
            return false;
        else
            return true;
    }

    public void consultarEvaluacion(Empleado empleado) {
        // Metodo consultar una evaluacion según un empleado
        ArrayList<Evaluacion> evaluaciones = null; // Asginar valor
        for (Evaluacion evaluacion : evaluaciones) {
            // Se muestran las evaluaciones
        }
        String res = null; // Asginar valor de seleccion
        evaluaciones.get(Integer.parseInt(res));
    }

    public void agregarEvaluacion(Empleado empleado) {
        // Metodo agregar una evaluacion a un empleado

        // Asignar valores a conveniencia
        String resultado = null, comentarios = null, areaEvaluada = null,
                nombre = null, descripccion = null;
        int calificacion = 0, id = 0;
        String[] criterios = null;
        boolean estado = true;
        LocalDateTime fecha = null;

        Evaluacion evaluacion = new Evaluacion(resultado, comentarios, calificacion,
                criterios, areaEvaluada, id, nombre,
                fecha, descripccion, estado);
        // Evaluacion.agregarEvaluacion //<-- falta este metodo en Evaluacion
    }

    public void modificarEvaluacion(Empleado empleado) {
        // Metodo para modificar los datos de una evaluacion
        ArrayList<Evaluacion> evaluaciones = null; // Asginar valor
        for (Evaluacion evaluacion : evaluaciones) {
            // Se muestran las evaluaciones
        }
        String res = null; // Asginar valor de seleccion
        switch (res) {
            case "resultado":
                evaluaciones.get(Integer.parseInt(res)).setResultado("");
                break;
            case "comentarios":
                evaluaciones.get(Integer.parseInt(res)).setComentarios("");
                break;
            case "calificacion":
                evaluaciones.get(Integer.parseInt(res)).setCalificacion(0);
                break;
            case "criterios":
                evaluaciones.get(Integer.parseInt(res)).setCriterios(null);
                break;
            case "areaEvaluada":
                evaluaciones.get(Integer.parseInt(res)).setAreaEvaluada("");
                break;
        }

    }

    /////////////////////////// CASOS DE USO////////////////////////////////////////
    public void gestionarRecompensa(Empresa empresa, String idDepartamento, String idEmpleado) {
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        this.verRecompensas(empleado);
        // Nota: Todas las condiciones son momentaneas, se cambian luego según
        // conveniencia para la vista
        if (1 == 1) {
            // Si se elige operar con una recompensa
            String recompensa = this.indicarDatosRecompensa(empleado);
            if (1 == 1) {
                // Si se elige agregar una recompensa
                while (!recompensa.equals(null)) {
                    // Mientras el elemento indicado exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().add(recompensa);
            }
            if (2 == 2) {
                // Si se elige eliminar una recompensa
                while (recompensa.equals(null)) {
                    // Mientras el elemento indicado no exista
                    recompensa = this.indicarDatosRecompensa(empleado);
                }
                empleado.getBeneficios().remove(recompensa);
            }
            this.verRecompensas(empleado);
        } else if (2 == 2) {
            // Si se elige operar con un reconocimiento
            String reconocimiento = this.indicarDatosRecompensa(empleado);
            if (1 == 1) {
                // Si se elige agregar un reconocimiento
                while (!reconocimiento.equals(null)) {
                    // Mientras el elemento indicado exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().add(reconocimiento);
            } else if (1 == 1) {
                // Si se elige eliminar un reconocimiento
                while (reconocimiento.equals(null)) {
                    // Mientras el elemento indicado no exista
                    reconocimiento = this.indicarDatosRecompensa(empleado);
                }
                empleado.getReconocimientos().remove(reconocimiento);
            }
            this.verRecompensas(empleado);
        } else {
            // Si se elige salir
        }
    }

    public void evaluarRendimiento(Empresa empresa, String idDepartamento, String idEmpleado) {
        // Metodo que permite evaluar el rendimiento de un empleado
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        boolean tiene = tieneEvaluaciones(empleado);
        String res = null; // Asignar valor de respuesta
        if (tiene == false) {
            if (res.equals("Agregar")) {
                // Se agrega una evaluacion a un empleado
                this.agregarEvaluacion(empleado);
            } else if (res.equals("Salir")) {
                // Salir de evaluarRendimiento
            }
        } else if (tiene == true) {
            // Se consulta una evaluacion de un empleado
            if (res.equals("Consultar")) {
                this.consultarEvaluacion(empleado);
            } else if (res.equals("Modificar")) {
                // Se modifica los datos de una evaluacion de un empleado
                this.modificarEvaluacion(empleado);
            }
        }

    }

    public Empleado planificarSucesion(Departamento departamento, String idEmpleado) {
        // Método para planificar la sucesión
        Empleado empleado = buscarEmpleado(departamento, idEmpleado);
        String plan = null; // Agregar valor a conveniencia
        // departamento.agregarPlanSucesion(plan); //Habria que validar el plan de
        // sucesion en Departamento

        // empleado.mostrarDatos(); //Se muestran los datos del empleado

        if (empleado != null) {
            return empleado;
        } else {
            return null; // No hay empleado para sucesión
        }
    }

    public void asignarTarea(Departamento departamento, String idEmpleado, String tipo) {
        // Método para asignar una tarea para planificar la formación y desarrollo de un
        // empleado

        if (tipo.equals("evaluación de formación") || tipo.equals("evaluacion de formacion")) {
            // Evaluacion evaluacion = new Evaluacion();
        }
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

    public void initializeComboBoxDepartamentos() {
        Set<Departamento> listaDepartamentos = TriUnityHR.empresa.getListaDepartamentos();
        Set<String> listaNombresDepartamentos = new HashSet<>();
        for (Departamento departamento : listaDepartamentos) {
            listaNombresDepartamentos.add(departamento.getNombreDepartamento());
        }
        comboBoxDepartamentos.getItems().setAll(listaNombresDepartamentos);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeComboBoxDepartamentos();
    }

    public void reloadButton(ActionEvent actionEvent) {
        initializeComboBoxDepartamentos();
    }

    @FXML
    public void handleSelectEmpleadoButton(ActionEvent actionEvent) {
        Empleado empleadoSeleccionado = tabla.getSelectionModel().getSelectedItem();
        if (empleadoSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al mostrar el empleado");
            alert.setContentText("No se ha seleccionado ningún empleado");
            alert.showAndWait();
            return;
        }
        mostrarEmpleado(empleadoSeleccionado);
        tabla.refresh();
    }

    private void mostrarEmpleado(Empleado empleado) {
        fieldID.setText(String.valueOf(empleado.getIdentificacion()));
        fieldPuesto.setText(empleado.getPuesto());
        fieldFechaContratacion.setText("14/12/2022");
        fieldNombre.setText(empleado.getNombre());
        fieldEdad.setText(String.valueOf(empleado.getEdad()));
        fieldGenero.setText(String.valueOf(empleado.getSexo()));
        fieldSalario.setText("1232.32");
        fieldCorreo.setText(empleado.getCorreo());
    }

}
