package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class RostoController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_hidratar;

    @FXML
    private Button bt_limpar;

    @FXML
    private Button bt_maquiar;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_olho;

    @FXML
    private TextField txt_nariz;

    @FXML
    private TextField txt_boca;

    private final RostoConexaoDAO dao = new RostoConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Rosto novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirRosto(novo);
            Alertas.info("Rosto criado com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Rosto> lista = dao.getListaRosto();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Rosto item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Rosto atualizado = lerCampos();
        if (atualizado == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarRosto(id, atualizado);
            if (linhas == 0) {
                Alertas.aviso("Nenhum rosto encontrado com o ID " + id);
                return;
            }
            Alertas.info("Rosto atualizado com sucesso!");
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
            int linhas = dao.deletarRosto(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhum rosto encontrado com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Rosto deletado com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_hidratar(ActionEvent event) {
        Rosto atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.hidratar());
    }

    @FXML
    void ir_limpar(ActionEvent event) {
        Rosto atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.limpar());
    }

    @FXML
    void ir_maquiar(ActionEvent event) {
        Rosto atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.maquiar());
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Rosto lerCampos() {
        if (txt_olho.getText().isBlank() || txt_nariz.getText().isBlank() || txt_boca.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String olho = txt_olho.getText().trim();
        String nariz = txt_nariz.getText().trim();
        String boca = txt_boca.getText().trim();
        return new Rosto(olho, nariz, boca);
    }

    private void limparCampos() {
        txt_olho.clear();
        txt_nariz.clear();
        txt_boca.clear();
    }
}
