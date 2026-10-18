package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class ArvoreController {
    @FXML
    private Button bt_cair;

    @FXML
    private Button bt_crescer;

    @FXML
    private Button bt_florescer;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_especie_arvore;

    @FXML
    void ir_cair(ActionEvent event) {
        String especie = txt_especie_arvore.getText();
        String folhagem = "coração";
        double tamanho = 0.13;

        Arvore c = new Arvore(folhagem, especie,tamanho);
        String mensagem = c.cair();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_crescer(ActionEvent event) {
        String especie = txt_especie_arvore.getText();
        String folhagem = "coração";
        double tamanho = 0.13;

        Arvore a = new Arvore(folhagem, especie,tamanho);
        String mensagem = a.crescer();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_florescer(ActionEvent event) {
        String especie = txt_especie_arvore.getText();
        String folhagem = "coração";
        double tamanho = 0.13;

        Arvore f = new Arvore(folhagem, especie, tamanho);
        String mensagem = f.florescer();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }



}
