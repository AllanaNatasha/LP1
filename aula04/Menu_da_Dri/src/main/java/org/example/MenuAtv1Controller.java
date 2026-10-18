package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MenuAtv1Controller {

    @FXML
    private Button bt_aluguel;

    @FXML
    private Button bt_camelo_classe;

    @FXML
    private Button bt_compra;

    @FXML
    private Button bt_login;

    @FXML
    private Button bt_multiplo;

    @FXML
    private Button bt_temperatura;

    @FXML
    private Button bt_viagem;

    @FXML
    void ir_home(ActionEvent event) throws IOException {
        App.setRoot("menu_primario");

    }


    @FXML
    void ir_para_aluguel(ActionEvent event) throws IOException {
        App.setRoot("aluguel_de_carros");
    }

    @FXML
    void ir_para_camelo(ActionEvent event) throws IOException {
        App.setRoot("camelo");

    }

    @FXML
    void ir_para_compra(ActionEvent event) throws IOException {
        App.setRoot("compra_mercado");
    }

    @FXML
    void ir_para_login(ActionEvent event) throws IOException{
        App.setRoot("login");
    }

    @FXML
    void ir_para_multiplo(ActionEvent event) throws IOException{
        App.setRoot("multiplo");
    }

    @FXML
    void ir_para_temperatura(ActionEvent event) throws IOException {
        App.setRoot("media_temperatura");
    }

    @FXML
    void ir_para_viagem(ActionEvent event) throws IOException {
        App.setRoot("calculadora_viagem");
    }

}

