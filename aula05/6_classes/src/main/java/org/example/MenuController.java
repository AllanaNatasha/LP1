package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MenuController {

    @FXML
    private Button bt_bicicleta;

    @FXML
    private Button bt_cabelo;

    @FXML
    private Button bt_colecao;

    @FXML
    private Button bt_desenho;

    @FXML
    private Button bt_mascara;

    @FXML
    private Button bt_rosto;

    @FXML
    void ir_bicicleta(ActionEvent event) throws IOException {
        App.setRoot("bicicleta");
    }

    @FXML
    void ir_cabelo(ActionEvent event) throws IOException {
        App.setRoot("salao");
    }

    @FXML
    void ir_colecao(ActionEvent event) throws IOException {
        App.setRoot("colecao");
    }

    @FXML
    void ir_desenho(ActionEvent event) throws IOException {
        App.setRoot("desenho");
    }

    @FXML
    void ir_mascara(ActionEvent event) throws IOException {
        App.setRoot("mascara");
    }

    @FXML
    void ir_rosto(ActionEvent event) throws IOException {
        App.setRoot("rosto");
    }
}
