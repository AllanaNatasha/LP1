package org.example;

import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class Alertas {

    public static void info(String mensagem) {
        exibir(Alert.AlertType.INFORMATION, mensagem);
    }

    public static void aviso(String mensagem) {
        exibir(Alert.AlertType.WARNING, mensagem);
    }

    public static void erro(String mensagem) {
        exibir(Alert.AlertType.ERROR, mensagem);
    }

    public static void lista(String texto) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Consulta");
        alert.setHeaderText("Itens cadastrados");
        TextArea area = new TextArea(texto);
        area.setEditable(false);
        area.setPrefRowCount(12);
        area.setPrefColumnCount(45);
        alert.getDialogPane().setContent(area);
        alert.showAndWait();
    }

    public static Long pedirId(String titulo) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Informe o ID");
        dialog.setHeaderText(titulo);
        dialog.setContentText("ID:");
        Optional<String> resposta = dialog.showAndWait();
        if (resposta.isEmpty()) {
            return null;
        }
        return lerId(resposta.get());
    }

    public static Long lerId(String texto) {
        if (texto == null || texto.isBlank()) {
            aviso("Informe o ID do registro.");
            return null;
        }
        try {
            return Long.parseLong(texto.trim());
        } catch (NumberFormatException e) {
            aviso("ID inválido.");
            return null;
        }
    }

    private static void exibir(Alert.AlertType tipo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
