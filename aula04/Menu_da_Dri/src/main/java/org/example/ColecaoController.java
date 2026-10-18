package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import java.io.IOException;

public class ColecaoController {
    @FXML
    private Button bt_adicionar;

    @FXML
    private Button bt_retirar;

    @FXML
    private Button bt_vender;

    @FXML
    private Button bt_voltar;

    @FXML
    void ir_adicionar(ActionEvent event) {
        String tipo = "verão";
        int quantidade = 4;
        double valor = 105.90;

        Colecao a = new Colecao(tipo,quantidade, valor);
        String mensagem = a.adicionar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_retirar(ActionEvent event) {
        String tipo = "verão";
        int quantidade = 4;
        double valor = 105.90;

        Colecao b = new Colecao(tipo,quantidade, valor);
        String mensagem = b.retirar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_vender(ActionEvent event) {
        String tipo = "verão";
        int quantidade = 4;
        double valor = 105.90;

        Colecao c = new Colecao(tipo,quantidade, valor);
        String mensagem = c.vender();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
