package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {


    @FXML
    private Button bt_entrar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_login;

    @FXML
    private TextField txt_senha;

    @FXML
    void ir_logar(ActionEvent event) {
        int entrada = Integer.parseInt(txt_senha.getText());
        Login l = new Login();
        String mensagem = l.login(entrada);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_login.clear();
        txt_senha.clear();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }


}
