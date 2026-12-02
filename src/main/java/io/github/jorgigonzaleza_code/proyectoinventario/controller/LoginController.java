package io.github.jorgigonzaleza_code.proyectoinventario.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private Label lblError;

    @FXML
    private PasswordField txtClave;

    @FXML
    private TextField txtUsuario;

    private final String USUARIO_VALIDO = "Jorge";
    private final String CLAVE_VALIDA = "23a71B1971";

    @FXML
    void iniciarSesion(ActionEvent event) {
        String usuarioIngresado = txtUsuario.getText();
        String claveIngresada = txtClave.getText();

        if (usuarioIngresado.equals(USUARIO_VALIDO) && claveIngresada.equals(CLAVE_VALIDA)) {
            cambiarAVistaPrincipal(event);
        } else {
            lblError.setText("Usuario o contraseña incorrectos");
        }

    }

    private void cambiarAVistaPrincipal(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/io/github/jorgigonzaleza_code/proyectoinventario/VistaPrincipal.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
