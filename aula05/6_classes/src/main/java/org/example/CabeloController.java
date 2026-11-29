package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class CabeloController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_pintar;

    @FXML
    private Button bt_cortar;

    @FXML
    private Button bt_lavar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_cor;

    @FXML
    private TextField txt_corte;

    @FXML
    private TextField txt_textura;

    private final CabeloConexaoDAO dao = new CabeloConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Cabelo novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirCabelo(novo);
            Alertas.info("Cabelo criado com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Cabelo> lista = dao.getListaCabelo();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Cabelo item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Cabelo atualizado = lerCampos();
        if (atualizado == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarCabelo(id, atualizado);
            if (linhas == 0) {
                Alertas.aviso("Nenhum cabelo encontrado com o ID " + id);
                return;
            }
            Alertas.info("Cabelo atualizado com sucesso!");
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
            int linhas = dao.deletarCabelo(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhum cabelo encontrado com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Cabelo deletado com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_pintar(ActionEvent event) {
        Cabelo atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.pintar());
    }

    @FXML
    void ir_cortar(ActionEvent event) {
        Cabelo atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.cortar());
    }

    @FXML
    void ir_lavar(ActionEvent event) {
        Cabelo atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.lavar());
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Cabelo lerCampos() {
        if (txt_cor.getText().isBlank() || txt_corte.getText().isBlank() || txt_textura.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String cor = txt_cor.getText().trim();
        double tamanho;
        try {
            tamanho = Double.parseDouble(txt_corte.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            Alertas.aviso("Informe um número válido para tamanho.");
            return null;
        }
        String textura = txt_textura.getText().trim();
        return new Cabelo(cor, tamanho, textura);
    }

    private void limparCampos() {
        txt_cor.clear();
        txt_corte.clear();
        txt_textura.clear();
    }
}
