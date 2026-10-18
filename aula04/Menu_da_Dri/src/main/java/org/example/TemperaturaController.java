package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class TemperaturaController {

    @FXML
    private Button bt_calcular;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_abr;

    @FXML
    private TextField txt_ago;

    @FXML
    private TextField txt_dez;

    @FXML
    private TextField txt_fev;

    @FXML
    private TextField txt_jan;

    @FXML
    private TextField txt_jul;

    @FXML
    private TextField txt_jun;

    @FXML
    private TextField txt_mai;

    @FXML
    private TextField txt_mar;

    @FXML
    private TextField txt_nov;

    @FXML
    private TextField txt_out;

    @FXML
    private TextField txt_set;

    @FXML
    void calcular_media(ActionEvent event) {
        int jan = Integer.parseInt(txt_jan.getText());
        int fev = Integer.parseInt(txt_fev.getText());
        int mar = Integer.parseInt(txt_mar.getText());
        int abr = Integer.parseInt(txt_abr.getText());
        int mai = Integer.parseInt(txt_mai.getText());
        int jun = Integer.parseInt(txt_jun.getText());
        int jul = Integer.parseInt(txt_jul.getText());
        int ago = Integer.parseInt(txt_ago.getText());
        int set = Integer.parseInt(txt_set.getText());
        int out = Integer.parseInt(txt_out.getText());
        int nov = Integer.parseInt(txt_nov.getText());
        int dez = Integer.parseInt(txt_dez.getText());

        Temperatura t = new Temperatura();

        String mensagem = t.temperatura(jan, fev, mar, abr, mai, jun, jul, ago, set, out, nov, dez);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_abr.clear();
        txt_ago.clear();
        txt_dez.clear();
        txt_fev.clear();
        txt_jan.clear();
        txt_jul.clear();
        txt_jun.clear();
        txt_mai.clear();
        txt_mar.clear();
        txt_nov.clear();
        txt_out.clear();
        txt_set.clear();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }


}
