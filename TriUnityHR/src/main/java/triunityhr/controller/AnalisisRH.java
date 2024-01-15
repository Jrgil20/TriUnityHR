package triunityhr.controller;

import java.awt.event.ActionEvent;
import java.net.URL;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.Set;

import javafx.event.ActionEvent;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import triunityhr.model.Empresa;
import triunityhr.TriUnityHR;
import triunityhr.model.Contrato;
import triunityhr.model.Deduccion;
import triunityhr.model.Departamento;
import triunityhr.model.Empleado;
import triunityhr.model.Evaluacion;
import triunityhr.model.Evento;
import triunityhr.model.Informe;
import triunityhr.model.PlanDeContratacion;

public class AnalisisRH implements Employee, Initializable {

    @FXML
    LineChart<?, ?> graficoAsistencias;
    @FXML
    BarChart<?, ?> graficoBonos;
    @FXML
    BarChart<?, ?> graficoDeducciones;

    @FXML
    ComboBox<String> comboBoxElegirDepartamento;

    @FXML
    Button rButton;

    public void initializeComboBoxDepartamentos() {
        Set<Departamento> listaDepartamentos = TriUnityHR.empresa.getListaDepartamentos();
        Set<String> listaNombresDepartamentos = new HashSet<>();
        for (Departamento departamento : listaDepartamentos) {
            listaNombresDepartamentos.add(departamento.getNombreDepartamento());
        }
        comboBoxElegirDepartamento.getItems().setAll(listaNombresDepartamentos);
    }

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

    public void planificarContratacion(Empresa empresa, String idDepartamento) {
        // Metodo para planificar una contratacion para un departamento
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        PlanDeContratacion solicitud = new PlanDeContratacion(null, null,
                null, null); // Asignar valores convenientes
        Evaluacion evaluacion = new Evaluacion(null, null, 0, null,
                null, 0, null, null, null, false); // Asignar valores convenientes

        if (1 == 1) {// La condicion deberia ser evaluacion aprobada o reprobada, en cada caso se be
                     // operar con el plan de contratacion

            // solicitud.setEstado(true);
        } else {

            // solicitud.setEstado(false);
        }

    }

    public void generarInformes(Empresa empresa, String idDepartamento) {
        // Metodo para generar informes
        Departamento departamento = elegirDepartamento(empresa, idDepartamento);
        ArrayList<Empleado> listaEmpleados = new ArrayList<Empleado>(departamento.getListaEmpleados());
        String nombreAux, puestoAux, datosInforme = "", analisisInforme = "";
        int contPuestos = 0;
        ArrayList<String> listaPuestos = new ArrayList<String>();

        for (Empleado empleado : listaEmpleados) {
            if (!listaPuestos.contains(empleado.getPuesto())) {
                listaPuestos.add(empleado.getPuesto());
            }
        }

        for (String puesto : listaPuestos) {
            if (puesto != null) {
                for (Empleado empleado : listaEmpleados) {
                    if (empleado.getPuesto().equals(puesto)) {
                        contPuestos++;
                    }
                }
                datosInforme = datosInforme + "\nEl puesto " + puesto + " tiene " + contPuestos + " empleados"; // texto
                                                                                                                // generico
                                                                                                                // para
                                                                                                                // el
                                                                                                                // informe
                if (contPuestos > 10) { // el 10 es un valor generico para poder saber las
                                        // necesidades del departamento para un puesto x
                    analisisInforme = datosInforme + "\nEl puesto " + puesto + " tiene vacantes"; // texto generico para
                                                                                                  // el informe
                }
                contPuestos = 0;
            }
        }

        Informe informe = new Informe(0, null, datosInforme, analisisInforme); // Asignar valores convenientes
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        initializeComboBoxDepartamentos();
    }

    @FXML
    public void cargarGraficos(javafx.event.ActionEvent actionEvent) {
        Random rand = new Random();

        // Limpiar los datos de los gráficos
        graficoBonos.getData().clear();
        graficoDeducciones.getData().clear();
        graficoAsistencias.getData().clear();

        XYChart.Series set1 = new XYChart.Series<>();
        set1.getData().add(new XYChart.Data("Enero", rand.nextInt(50000)));
        set1.getData().add(new XYChart.Data("Mayo", rand.nextInt(50000)));
        set1.getData().add(new XYChart.Data("Febrero", rand.nextInt(50000)));
        graficoBonos.getData().addAll(set1);

        XYChart.Series set2 = new XYChart.Series<>();
        set2.getData().add(new XYChart.Data("Enero", rand.nextInt(50000)));
        set2.getData().add(new XYChart.Data("Mayo", rand.nextInt(50000)));
        set2.getData().add(new XYChart.Data("Febrero", rand.nextInt(50000)));
        graficoDeducciones.getData().addAll(set2);

        XYChart.Series set3 = new XYChart.Series();
        set3.getData().add(new XYChart.Data(32, rand.nextInt(60)));
        set3.getData().add(new XYChart.Data(12, rand.nextInt(60)));
        set3.getData().add(new XYChart.Data(43, rand.nextInt(60)));
        graficoAsistencias.getData().addAll(set3);
    }
}
