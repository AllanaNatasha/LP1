package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class MascaraController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_pendurar;

    @FXML
    private Button bt_produzir;

    @FXML
    private Button bt_restaurar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_material;

    @FXML
    private TextField txt_estampa;

    @FXML
    private TextField txt_estilo;

    private final MascaraConexaoDAO dao = new MascaraConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Mascara novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirMascara(novo);
            Alertas.info("Máscara criada com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Mascara> lista = dao.getListaMascara();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Mascara item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Mascara atualizada = lerCampos();
        if (atualizada == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarMascara(id, atualizada);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma máscara encontrada com o ID " + id);
                return;
            }
            Alertas.info("Máscara atualizada com sucesso!");
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao atualizar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_deletar(ActionEvent event) {
        Long id = Alertas.pedirId("Digite o ID para deletar");
        if (id == null) return;

        try {
            int linhas = dao.deletarMascara(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma máscara encontrada com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Máscara deletada com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_pendurar(ActionEvent event) {
        Mascara atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.pendurar());
    }

    @FXML
    void ir_produzir(ActionEvent event) {
        Mascara atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.produzir());
    }

    @FXML
    void ir_restaurar(ActionEvent event) {
        Mascara atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.restaurar());
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Mascara lerCampos() {
        if (txt_material.getText().isBlank() || txt_estampa.getText().isBlank() || txt_estilo.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String material = txt_material.getText().trim();
        String estampa = txt_estampa.getText().trim();
        String estilo = txt_estilo.getText().trim();
        return new Mascara(material, estampa, estilo);
    }

    private void limparCampos() {
        txt_material.clear();
        txt_estampa.clear();
        txt_estilo.clear();
    }
}
