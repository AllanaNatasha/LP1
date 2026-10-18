package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MenuAtv2Controller {

    @FXML
    private Button bt_arvore;

    @FXML
    private Button bt_bicicleta;

    @FXML
    private Button bt_cabelo;

    @FXML
    private Button bt_camisa;

    @FXML
    private Button bt_colecao;

    @FXML
    private Button bt_exposicao;

    @FXML
    private Button bt_gravata;

    @FXML
    private Button bt_mascara;

    @FXML
    private Button bt_pessoa;

    @FXML
    private Button bt_rosto;

    @FXML
    private Button bt_terno;

    @FXML
    void ir_home(ActionEvent event) throws IOException {
        App.setRoot("menu_primario");
    }

    @FXML
    void ir_para_arvore(ActionEvent event) throws IOException {
        App.setRoot("arvore");
    }

    @FXML
    void ir_para_bicicleta(ActionEvent event) throws IOException {
        App.setRoot("bicicleta");
    }

    @FXML
    void ir_para_cabelo(ActionEvent event) throws IOException {
        App.setRoot("salao");
    }

    @FXML
    void ir_para_camisa(ActionEvent event) throws IOException {
        App.setRoot("camisa");
    }

    @FXML
    void ir_para_colecao(ActionEvent event) throws IOException {
        App.setRoot("colecao");
    }

    @FXML
    void ir_para_exposicao(ActionEvent event) throws IOException {
        App.setRoot("desenho");
    }

    @FXML
    void ir_para_gravata(ActionEvent event) throws IOException {
        App.setRoot("gravata");
    }

    @FXML
    void ir_para_mascara(ActionEvent event) throws IOException {
        App.setRoot("mascara");
    }

    @FXML
    void ir_para_pessoa(ActionEvent event) throws IOException {
        App.setRoot("pessoa");
    }

    @FXML
    void ir_para_rosto(ActionEvent event) throws IOException {
        App.setRoot("rosto");
    }

    @FXML
    void ir_para_terno(ActionEvent event) throws IOException {
        App.setRoot("terno");
    }

}

