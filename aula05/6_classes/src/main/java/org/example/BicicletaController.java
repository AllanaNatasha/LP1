package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class BicicletaController {

    @FXML
    private Button bt_criar;

    @FXML
    private Button bt_consultar;

    @FXML
    private Button bt_atualizar;

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_pedalar;

    @FXML
    private Button bt_quebrar;

    @FXML
    private Button bt_trocar_cor;

    @FXML
    private Button bt_voltar;

    @FXML
    private TextField txt_cor;

    @FXML
    private TextField txt_modelo_bike;

    @FXML
    private TextField txt_marca;

    private final BicicletaConexaoDAO dao = new BicicletaConexaoDAO();

    @FXML
    void ir_criar(ActionEvent event) {
        Bicicleta novo = lerCampos();
        if (novo == null) return;

        try {
            long id = dao.inserirBicicleta(novo);
            Alertas.info("Bicicleta criada com sucesso! ID: " + id);
            limparCampos();
        } catch (SQLException ex) {
            Alertas.erro("Erro ao criar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_consultar(ActionEvent event) {
        limparCampos();
        try {
            ArrayList<Bicicleta> lista = dao.getListaBicicleta();
            if (lista.isEmpty()) {
                Alertas.aviso("Nenhum registro cadastrado.");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (Bicicleta item : lista) {
                sb.append(item).append("\n");
            }
            Alertas.lista(sb.toString());
        } catch (SQLException ex) {
            Alertas.erro("Erro ao consultar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_atualizar(ActionEvent event) {
        Bicicleta atualizada = lerCampos();
        if (atualizada == null) return;

        Long id = Alertas.pedirId("Digite o ID para atualizar");
        if (id == null) return;

        try {
            int linhas = dao.atualizarBicicleta(id, atualizada);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma bicicleta encontrada com o ID " + id);
                return;
            }
            Alertas.info("Bicicleta atualizada com sucesso!");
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
            int linhas = dao.deletarBicicleta(id);
            if (linhas == 0) {
                Alertas.aviso("Nenhuma bicicleta encontrada com o ID " + id);
                return;
            }
            limparCampos();
            Alertas.info("Bicicleta deletada com sucesso!");
        } catch (SQLException ex) {
            Alertas.erro("Erro ao deletar: " + ex.getMessage());
        }
    }

    @FXML
    void ir_pedalar(ActionEvent event) {
        Bicicleta atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.pedalar());
    }

    @FXML
    void ir_quebrar(ActionEvent event) {
        Bicicleta atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.quebrar());
    }

    @FXML
    void ir_trocar_cor(ActionEvent event) {
        Bicicleta atual = lerCampos();
        if (atual == null) return;

        Alertas.info(atual.setCor(txt_cor.getText()));
    }

    @FXML
    void voltar_ant(ActionEvent event) throws IOException {
        App.setRoot("menu_crud");
    }

    private Bicicleta lerCampos() {
        if (txt_cor.getText().isBlank() || txt_modelo_bike.getText().isBlank() || txt_marca.getText().isBlank()) {
            Alertas.aviso("Preencha todos os campos!");
            return null;
        }
        String cor = txt_cor.getText().trim();
        String modelo = txt_modelo_bike.getText().trim();
        String marca = txt_marca.getText().trim();
        return new Bicicleta(cor, modelo, marca);
    }

    private void limparCampos() {
        txt_cor.clear();
        txt_modelo_bike.clear();
        txt_marca.clear();
    }
}
