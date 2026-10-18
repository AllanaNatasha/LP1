package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class GravataController {

    Gravata g;


    @FXML
    private Button bt_amarrar;

    @FXML
    private Button bt_passar;

    @FXML
    private Button bt_pendurar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_estampa;

    @FXML
    private TextField txt_modelo;

    @FXML
    private TextField txt_textura;

    @FXML
    void ir_amarrar(ActionEvent event) {
        String textura = txt_textura.getText();
        String estampa = txt_estampa.getText();
        String modelo = txt_modelo.getText();

        g = new Gravata(textura, estampa, modelo);
        String mensagem = g.amarrar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_textura.clear();
        txt_estampa.clear();
        txt_modelo.clear();
    }

    @FXML
    void ir_passar(ActionEvent event) {

        String textura = txt_textura.getText();
        String estampa = txt_estampa.getText();
        String modelo = txt_modelo.getText();

        g = new Gravata(textura, estampa, modelo);
        String mensagem = g.passar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
        txt_textura.clear();
        txt_estampa.clear();
        txt_modelo.clear();
    }

    @FXML
    void ir_pendurar(ActionEvent event) {
        String textura = txt_textura.getText();
        String estampa = txt_estampa.getText();
        String modelo = txt_modelo.getText();

        g = new Gravata(textura, estampa, modelo);
        String mensagem = g.pendurar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_textura.clear();
        txt_estampa.clear();
        txt_modelo.clear();

    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
