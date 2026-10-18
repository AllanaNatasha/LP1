package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class BicicletaController {

    @FXML
    private Button bt_pedalar;

    @FXML
    private Button bt_quebrar;

    @FXML
    private Button bt_trocar_cor;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_marca;

    @FXML
    private TextField txt_modelo_bike;

    @FXML
    void ir_pedalar(ActionEvent event) {
        String cor = "amarelo";
        String modelo = txt_modelo_bike.getText();
        String marca = txt_marca.getText();

        Bicicleta a = new Bicicleta(cor, modelo, marca);
        String mensagem = a.pedalar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_quebrar(ActionEvent event) {
        String cor = "amarelo";
        String modelo = txt_modelo_bike.getText();
        String marca = txt_marca.getText();

        Bicicleta b = new Bicicleta(cor, modelo, marca);
        String mensagem = b.quebrar();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

    }

    @FXML
    void ir_trocar_cor(ActionEvent event) {
        String cor = "amarelo";
        String modelo = txt_modelo_bike.getText();
        String marca = txt_marca.getText();

        Bicicleta c = new Bicicleta(cor, modelo, marca);
        String mensagem = c.setCor(cor);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
