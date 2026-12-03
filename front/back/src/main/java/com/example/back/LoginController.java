
package com.example.back;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    private String key = "1234";

    @FXML
    private TextField txtKey;

    @FXML
    protected void onLoginButtonClick(ActionEvent event) throws IOException {

        if (txtKey.getText().equals(key)) {

            DesktopSession.token = "";

            showMessage(
                    Alert.AlertType.INFORMATION,
                    "Chave inicial correta!"
            );

            abrirMenu(event);

        } else {

            showMessage(
                    Alert.AlertType.ERROR,
                    "Chave inicial incorreta!"
            );
        }
    }

    private void abrirMenu(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/back/menu-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(scene);
    }

    private void showMessage(Alert.AlertType type, String msg) {

        Alert alerta = new Alert(type);
        alerta.setTitle("Mensagem do Sistema!");
        alerta.setHeaderText(null);
        alerta.setContentText(msg);
        alerta.showAndWait();
    }
}
