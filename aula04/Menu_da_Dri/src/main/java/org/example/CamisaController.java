package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import java.io.IOException;

public class CamisaController {
    @FXML
    private Button bt_passar;

    @FXML
    private Button bt_remendar;

    @FXML
    private Button bt_vestir;

    @FXML
    private Button bt_voltar;

    @FXML
    void ir_passar(ActionEvent event) {
        String tecido = "crepe";
        String tamanho = "P";
        String estampa = "Poá";

        Camisa a = new Camisa(tecido, tamanho, estampa);
        String mensagem = a.passar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_remendar(ActionEvent event) {
        String tecido = "crepe";
        String tamanho = "P";
        String estampa = "Poá";

        Camisa b = new Camisa(tecido, tamanho, estampa);
        String mensagem = b.remendar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_vestir(ActionEvent event) {
        String tecido = "crepe";
        String tamanho = "P";
        String estampa = "Poá";

        Camisa c = new Camisa(tecido, tamanho, estampa);
        String mensagem = c.vestir();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
