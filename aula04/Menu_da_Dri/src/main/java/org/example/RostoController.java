package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import java.io.IOException;

public class RostoController {
    @FXML
    private Button bt_hidratar;

    @FXML
    private Button bt_limpar;

    @FXML
    private Button bt_maquiar;

    @FXML
    private Button bt_voltar;

    @FXML
    void ir_hidratar(ActionEvent event) {
        String olho = "olho";
        String nariz = "nariz";
        String boca = "boca";

        Rosto a = new Rosto(olho, nariz, boca);
        String mensagem = a.hidratar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_limpar(ActionEvent event) {
        String olho = "olho";
        String nariz = "nariz";
        String boca = "boca";

        Rosto b = new Rosto(olho, nariz, boca);
        String mensagem = b.limpar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_maquiar(ActionEvent event) {
        String olho = "olho";
        String nariz = "nariz";
        String boca = "boca";

        Rosto c = new Rosto(olho, nariz, boca);
        String mensagem = c.maquiar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
