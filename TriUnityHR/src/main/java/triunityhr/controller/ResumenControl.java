package triunityhr.controller;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

public class ResumenControl implements Initializable {
    @FXML
    private HBox tarea1;
    @FXML
    private HBox tarea2;
    @FXML
    private HBox tarea3;

    @FXML
    public void handleTaskClick(MouseEvent event) {
        HBox hbox = (HBox) event.getSource();

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmación de aprbacion");
        alert.setHeaderText("Aprobar tarea");
        alert.setContentText("¿Estás seguro de que quieres aprobar el permiso de salida?");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            hbox.setVisible(false);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
    }
}
