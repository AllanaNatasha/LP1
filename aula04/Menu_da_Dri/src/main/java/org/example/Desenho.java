package org.example;

import java.util.Scanner;
public class Desenho {

    private String estilo;
    private String cor;
    private String autor;

    // Constructor
    public Desenho(String estilo, String cor, String autor) {
        this.estilo = estilo;
        this.cor = cor;
        this.autor = autor;
    }
    String mensagem = " ";

    String esbocar() {
        mensagem = "O artista " + autor + " está esboçando um desenho no estilo " + estilo;
        return mensagem;
    }

    String pintar() {
        mensagem = "O artista " + autor + " está pintando o desenho com a cor " + cor;
        return mensagem;
    }

    String apagar() {
        mensagem = "Você está apagando o desenho.";
        return mensagem;
    }
}
