package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class AluguelCarroController {
    @FXML
    private Button bt_voltar;

    @FXML
    private Button bt_calcular_valor_aluguel;

    @FXML
    private TextField txt_km_percorrido;

    @FXML
    private TextField txt_qtd_dias;

    @FXML
    void calcular_aluguel(ActionEvent event) {
        int qtd_dias = Integer.parseInt(txt_qtd_dias.getText());
        double km = Double.parseDouble(txt_km_percorrido.getText());
        AluguelCarro a = new AluguelCarro();
        String mensagem = a.aluguel(qtd_dias, km);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();

        txt_qtd_dias.clear();
        txt_km_percorrido.clear();
    }
    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }

}
