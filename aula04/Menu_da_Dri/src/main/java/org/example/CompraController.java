package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class CompraController {

    @FXML
    private Button bt_finalizar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_acucar;

    @FXML
    private TextField txt_arroz;

    @FXML
    private TextField txt_cafe;

    @FXML
    private TextField txt_extrato;

    @FXML
    private TextField txt_farinha;

    @FXML
    private TextField txt_feijao;

    @FXML
    private TextField txt_fuba;

    @FXML
    private TextField txt_macarrao;

    @FXML
    private TextField txt_oleo;

    @FXML
    private TextField txt_sal;

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }

    @FXML
    void ir_finalizar(ActionEvent event) {
    double arroz = Double.parseDouble(txt_arroz.getText());
    double feijao = Double.parseDouble(txt_feijao.getText());
    double oleo = Double.parseDouble(txt_oleo.getText());
    double acucar = Double.parseDouble(txt_acucar.getText());
    double cafe = Double.parseDouble(txt_cafe.getText());
    double macarrao = Double.parseDouble(txt_macarrao.getText());
    double farinha = Double.parseDouble(txt_farinha.getText());
    double fuba = Double.parseDouble(txt_fuba.getText());
    double molho = Double.parseDouble(txt_extrato.getText());
    double sal = Double.parseDouble(txt_sal.getText());
    Compra c = new Compra();
    String mensagem = c.compra(arroz, feijao, oleo, acucar, cafe, macarrao, farinha, fuba, molho, sal);

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setContentText(mensagem);
    alert.showAndWait();

        txt_acucar.clear();
        txt_arroz.clear();
        txt_cafe.clear();
        txt_extrato.clear();
        txt_farinha.clear();
        txt_feijao.clear();
        txt_fuba.clear();
        txt_macarrao.clear();
        txt_oleo.clear();
        txt_sal.clear();

    }

}

