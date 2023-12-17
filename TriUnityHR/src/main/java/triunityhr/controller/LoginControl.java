package triunityhr.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import triunityhr.model.Empresa;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class LoginControl implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private Button btnLogin;
    @FXML
    private TextField userTextField;
    @FXML
    private TextField passTextField;

    // aqui voy a modificar esto con la base de datos
    private boolean authorizeLogin() {
        return userTextField.getText().equals("admin") && passTextField.getText().equals("admin");
    }

    private void changeScene(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/view/dashboard.fxml")));
        Parent root = loader.load();

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Este método se encarga de validar el usuario y contraseña ingresados
     * en la interfaz gráfica de login.fxml
     */
    @FXML
    public void handleLoginButtonAction(ActionEvent event) throws IOException {
        if (authorizeLogin()) {
            changeScene(event);
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error de autenticación");
            alert.setContentText("Usuario o contraseña incorrectos");
            alert.showAndWait();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
