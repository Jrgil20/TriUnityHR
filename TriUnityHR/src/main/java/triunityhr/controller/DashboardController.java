package triunityhr.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import triunityhr.model.Empresa;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

        // BOTONES DEL SIDE MENU
        @FXML
        private Button btnResumen;
        @FXML
        private Button btnEmpleados;
        @FXML
        private Button btnReclutar;
        @FXML
        private Button btnTalento;
        @FXML
        private Button btnExperiencia;
        @FXML
        private Button btnAnalisis;

        // PANELES
        @FXML
        private Pane panelResumen;
        @FXML
        private Pane panelEmpleados;
        @FXML
        private Pane panelReclutar;
        @FXML
        private Pane panelTalento;
        @FXML
        private Pane panelExperiencia;
        @FXML
        private Pane panelAnalisis;

        // Controladores de los paneles
        @FXML
        private ResumenControl panelResumenController;
        @FXML
        private GestionRH panelEmpleadosController;
        @FXML
        private ReclutarController panelReclutarController;
        @FXML
        private TalentManagement panelTalentoController;
        @FXML
        private ExperienciaController panelExperienciaController;
        @FXML
        private AnalisisRH panelAnalisisController;

        @FXML
        private void handleButtonAction(ActionEvent event) {
                if (event.getSource() == btnResumen) {
                        estilosBotonSeleccionado(btnResumen);
                        mostrarPanel(panelResumen);
                } else if (event.getSource() == btnEmpleados) {
                        estilosBotonSeleccionado(btnEmpleados);
                        mostrarPanel(panelEmpleados);
                } else if (event.getSource() == btnReclutar) {
                        estilosBotonSeleccionado(btnReclutar);
                        mostrarPanel(panelReclutar);
                } else if (event.getSource() == btnTalento) {
                        estilosBotonSeleccionado(btnTalento);
                        mostrarPanel(panelTalento);
                        panelTalentoController.initializeComboBoxDepartamentos();
                } else if (event.getSource() == btnExperiencia) {
                        estilosBotonSeleccionado(btnExperiencia);
                        mostrarPanel(panelExperiencia);
                } else if (event.getSource() == btnAnalisis) {
                        estilosBotonSeleccionado(btnAnalisis);
                        mostrarPanel(panelAnalisis);
                        panelAnalisisController.initializeComboBoxDepartamentos();
                }
        }

        private void estilosBotonSeleccionado(Button boton) {
                btnResumen.getStyleClass().remove("selectedButton");
                btnEmpleados.getStyleClass().remove("selectedButton");
                btnReclutar.getStyleClass().remove("selectedButton");
                btnTalento.getStyleClass().remove("selectedButton");
                btnExperiencia.getStyleClass().remove("selectedButton");
                btnAnalisis.getStyleClass().remove("selectedButton");
                boton.getStyleClass().add("selectedButton");
        }

        private void mostrarPanel(Pane panel) {
                panelEmpleados.setVisible(false);
                panelResumen.setVisible(false);
                panelReclutar.setVisible(false);
                panelTalento.setVisible(false);
                panelExperiencia.setVisible(false);
                panelAnalisis.setVisible(false);
                panel.setVisible(true);
        }

        @Override
        public void initialize(URL location, ResourceBundle resources) {

        }
}
