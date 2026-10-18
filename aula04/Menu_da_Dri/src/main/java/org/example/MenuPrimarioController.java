package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.io.IOException;

public class MenuPrimarioController {

    @FXML
    private Button bt_classes_atv_01;


    @FXML
    private Button bt_classes_atv_02;

    @FXML
    void ir_para_menu_atv_01(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_01");
    }

    @FXML
    void ir_para_menu_atv_02(ActionEvent event) throws IOException {
        App.setRoot("menu_classes_atividade_02");

    }

}

