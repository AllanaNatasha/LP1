package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class MascaraController {

    Mascara m;
    String mensagem = " ";

    @FXML
    private Button bt_pendurar;

    @FXML
    private Button bt_produzir;

    @FXML
    private Button bt_restaurar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_estampa;

    @FXML
    private TextField txt_estilo;

    @FXML
    private TextField txt_material;

    @FXML
    void ir_pendurar(ActionEvent event) {
        String material = txt_material.getText();
        String estampa = txt_estampa.getText();
        String estilo = txt_estilo.getText();

        m = new Mascara(material, estampa, estilo);

        mensagem = m.pendurar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_produzir(ActionEvent event) {
        String material = txt_material.getText();
        String estampa = txt_estampa.getText();
        String estilo = txt_estilo.getText();

        m = new Mascara(material, estampa, estilo);

        mensagem = m.produzir();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_restaurar(ActionEvent event) {
        String material = txt_material.getText();
        String estampa = txt_estampa.getText();
        String estilo = txt_estilo.getText();

        m = new Mascara(material, estampa, estilo);

        mensagem = m.restaurar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
