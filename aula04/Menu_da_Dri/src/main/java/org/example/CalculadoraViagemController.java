package org.example;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class CalculadoraViagemController {
    @FXML
    private Button bt_calcular;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_distancia;

    @FXML
    private TextField txt_preco;

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }
    @FXML
    void calcular_viagem(ActionEvent event) {
        double dist = Double.parseDouble(txt_distancia.getText());
        double combustivel = Double.parseDouble(txt_preco.getText());
        CalculadoraViagem calc = new CalculadoraViagem();
        String mensagem = calc.calculadora(dist, combustivel);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_distancia.clear();
        txt_preco.clear();
    }

}
