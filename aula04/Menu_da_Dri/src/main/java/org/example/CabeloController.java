package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class CabeloController {

    Cabelo c;
    String mensagem = "";

    @FXML
    private Button bt_cortar;

    @FXML
    private Button bt_lavar;

    @FXML
    private Button bt_pintar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_cor;

    @FXML
    private TextField txt_corte;

    @FXML
    private TextField txt_textura;

    @FXML
    void ir_cortar(ActionEvent event) {
        String cor = txt_cor.getText();
        double tamanho = Double.parseDouble(txt_corte.getText());
        String textura = txt_textura.getText();

        c = new Cabelo(cor, tamanho, textura);
        mensagem = c.cortar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_lavar(ActionEvent event) {
        String cor = txt_cor.getText();
        double tamanho = Double.parseDouble(txt_corte.getText());
        String textura = txt_textura.getText();

        c = new Cabelo(cor, tamanho, textura);
        mensagem = c.lavar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_pintar(ActionEvent event) {
        String cor = txt_cor.getText();
        double tamanho = Double.parseDouble(txt_corte.getText());
        String textura = txt_textura.getText();

        c = new Cabelo(cor, tamanho, textura);
        mensagem = c.pintar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
