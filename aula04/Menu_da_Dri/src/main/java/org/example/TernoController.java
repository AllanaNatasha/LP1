package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class TernoController {
        Terno t;
        String mensagem = " ";
        @FXML
        private Button bt_engomar;

        @FXML
        private Button bt_lavar;

        @FXML
        private Button bt_voltar;

        @FXML
        private TextField txt_cor;

        @FXML
        private Button txt_passar;

        @FXML
        private TextField txt_tamanho;

        @FXML
        private TextField txt_tecido;

        @FXML
        void ir_engomar(ActionEvent event) {
        String cor = txt_cor.getText();
        String tamanho = txt_tamanho.getText();
        String tecido = txt_tecido.getText();

        t = new Terno(cor, tamanho, tecido);

        mensagem = t.engomar();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(mensagem);
            alert.showAndWait();
        }

        @FXML
        void ir_lavar(ActionEvent event) {
            String cor = txt_cor.getText();
            String tamanho = txt_tamanho.getText();
            String tecido = txt_tecido.getText();

            t = new Terno(cor, tamanho, tecido);

            mensagem = t.lavar();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(mensagem);
            alert.showAndWait();
        }

        @FXML
        void ir_passar(ActionEvent event) {
            String cor = txt_cor.getText();
            String tamanho = txt_tamanho.getText();
            String tecido = txt_tecido.getText();

            t = new Terno(cor, tamanho, tecido);

            mensagem = t.passar();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText(mensagem);
            alert.showAndWait();
        }

        @FXML
        void ir_voltar_ant(ActionEvent event) throws IOException {
            App.setRoot("menu_classes_atividade_02");
        }



}
