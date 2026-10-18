package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

import java.io.IOException;

public class CameloController {


        @FXML
        private Button bt_voltar;

        @FXML
        private Button bt_enviar_camelo;

        @FXML
        private TextField txt_qtd_camelo;

        @FXML
        private Label resposta_camelo;

        @FXML
        void voltar_ant(ActionEvent event) throws IOException {
                App.setRoot("menu_classes_atividade_01");
        }

        @FXML
        void calcular(ActionEvent event) {
                int qtd_camelo = Integer.parseInt(txt_qtd_camelo.getText());

                Camelo camelo = new Camelo();

                String mensagem = camelo.dividir_camelo(qtd_camelo);

                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setContentText(mensagem);
                alert.showAndWait();

                txt_qtd_camelo.clear();
        }


}
