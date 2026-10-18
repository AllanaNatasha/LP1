package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class DesenhoController {

    Desenho b;
    String estilo = "pontilhismo";
    String autor = "Allana";
    @FXML
    private Button bt_apagar;

    @FXML
    private Button bt_esbocar;

    @FXML
    private Button bt_pintar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_cor_desenho;

    @FXML
    void ir_apagar(ActionEvent event) {
        String estilo = "pontilhismo";
        String cor = txt_cor_desenho.getText();
        String autor = "Allana";

        Desenho a = new Desenho(estilo, cor, autor);
        String mensagem = a.apagar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_esbocar(ActionEvent event) {
        String cor = txt_cor_desenho.getText();

        b = new Desenho(estilo, cor, autor);
        String mensagem = b.esbocar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_pintar(ActionEvent event) {

        String cor = txt_cor_desenho.getText();


        b = new Desenho(estilo, cor, autor);
        String mensagem = b.pintar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_cor_desenho.clear();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }

}
