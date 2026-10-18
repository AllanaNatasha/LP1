package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;

public class PessoaController {
    Pessoa p;
    String mensagem = " ";

    @FXML
    private Button bt_gritar;

    @FXML
    private Button bt_pedalar;

    @FXML
    private Button bt_rir;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_altura;

    @FXML
    private TextField txt_idade;

    @FXML
    private TextField txt_nome;

    @FXML
    void ir_gritar(ActionEvent event) {
        String nome = txt_nome.getText();
        int idade = Integer.parseInt(txt_idade.getText());
        double altura = Double.parseDouble(txt_altura.getText());

        p = new Pessoa(nome, idade, altura);
        mensagem = p.gritar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_pedalar(ActionEvent event) {
        String nome = txt_nome.getText();
        int idade = Integer.parseInt(txt_idade.getText());
        double altura = Double.parseDouble(txt_altura.getText());

        p = new Pessoa(nome, idade, altura);
        mensagem = p.pedalar();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void ir_rir(ActionEvent event) {
        String nome = txt_nome.getText();
        int idade = Integer.parseInt(txt_idade.getText());
        double altura = Double.parseDouble(txt_altura.getText());

        p = new Pessoa(nome, idade, altura);
        mensagem = p.rir();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");
    }


}
