package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class DesenhoController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_apagar;

    @FXML
    private Button bt_esbocar;

    @FXML
    private Button bt_pintar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_estilo;

    @FXML
    private TextField txt_cor_desenho1;

    @FXML
    private TextField txt_autor;

    private final DesenhoConexaoDAO dao = new DesenhoConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Desenho novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirDesenho(novo);
            Alertas.info("Desenho criado com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Desenho> lista = dao.getListaDesenho();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Desenho item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Desenho atualizado = lerCampos();
        if (atualizado == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarDesenho(id, atualizado);
            if (linhas == 0) {
                Alertas.aviso("Nenhum desenho encontrado com o ID " + id);
                return;
            }
            Alertas.info("Desenho atualizado com sucesso!");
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
            int linhas = dao.deletarDesenho(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhum desenho encontrado com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Desenho deletado com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_esbocar(ActionEvent event) {
        Desenho atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.esbocar());
    }

    @FXML
    void ir_pintar(ActionEvent event) {
        Desenho atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.pintar());
    }

    @FXML
    void ir_apagar(ActionEvent event) {
        Desenho atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.apagar());
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Desenho lerCampos() {
        if (txt_estilo.getText().isBlank() || txt_cor_desenho1.getText().isBlank() || txt_autor.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String estilo = txt_estilo.getText().trim();
        String cor = txt_cor_desenho1.getText().trim();
        String autor = txt_autor.getText().trim();
        return new Desenho(estilo, cor, autor);
    }

    private void limparCampos() {
        txt_estilo.clear();
        txt_cor_desenho1.clear();
        txt_autor.clear();
    }
}
