package triunityhr.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

        //BOTONES DEL SIDE MENU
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

        //PANELES
        @FXML
        private Pane panelResumen;
        @FXML
        private Pane panelEmpleados;

        @FXML
        private void handleButtonAction( ActionEvent event) {
                if (event.getSource() == btnResumen) {
                        estilosBotonSeleccionado(btnResumen);
                } else if (event.getSource() == btnEmpleados) {
                        estilosBotonSeleccionado(btnEmpleados);
                } else if (event.getSource() == btnReclutar) {
                        estilosBotonSeleccionado(btnReclutar);
                } else if (event.getSource() == btnTalento) {
                        estilosBotonSeleccionado(btnTalento);
                } else if (event.getSource() == btnExperiencia) {
                        estilosBotonSeleccionado(btnExperiencia);
                } else if (event.getSource() == btnAnalisis) {
                        estilosBotonSeleccionado(btnAnalisis);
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

        private void mostrarPanel(Pane panel){
                panelEmpleados.setVisible(false);
                panelResumen.setVisible(false);
                panel.toFront();
                panel.setVisible(true);
        }

        @Override
        public void initialize(URL location, ResourceBundle resources) {

        }
}
