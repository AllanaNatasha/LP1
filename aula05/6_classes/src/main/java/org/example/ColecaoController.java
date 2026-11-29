package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class ColecaoController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_adicionar;

    @FXML
    private Button bt_retirar;

    @FXML
    private Button bt_vender;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_tipo;

    @FXML
    private TextField txt_quantidade;

    @FXML
    private TextField txt_valor;

    private final ColecaoConexaoDAO dao = new ColecaoConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Colecao novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirColecao(novo);
            Alertas.info("Coleção criada com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Colecao> lista = dao.getListaColecao();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Colecao item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Colecao atualizada = lerCampos();
        if (atualizada == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarColecao(id, atualizada);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma coleção encontrada com o ID " + id);
                return;
            }
            Alertas.info("Coleção atualizada com sucesso!");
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
            int linhas = dao.deletarColecao(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma coleção encontrada com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Coleção deletada com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_adicionar(ActionEvent event) {
        Colecao atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.adicionar());
        txt_quantidade.setText(String.valueOf(atual.getQuantidade()));
    }

    @FXML
    void ir_retirar(ActionEvent event) {
        Colecao atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.retirar());
        txt_quantidade.setText(String.valueOf(atual.getQuantidade()));
    }

    @FXML
    void ir_vender(ActionEvent event) {
        Colecao atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.vender());
        txt_quantidade.setText(String.valueOf(atual.getQuantidade()));
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Colecao lerCampos() {
        if (txt_tipo.getText().isBlank() || txt_quantidade.getText().isBlank() || txt_valor.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String tipo = txt_tipo.getText().trim();
        int quantidade;
        try {
            quantidade = Integer.parseInt(txt_quantidade.getText().trim());
        } catch (NumberFormatException ex) {
            Alertas.aviso("Informe um número inteiro válido para quantidade.");
            return null;
        }
        double valor;
        try {
            valor = Double.parseDouble(txt_valor.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            Alertas.aviso("Informe um número válido para valor.");
            return null;
        }
        return new Colecao(tipo, quantidade, valor);
    }

    private void limparCampos() {
        txt_tipo.clear();
        txt_quantidade.clear();
        txt_valor.clear();
    }
}
