package org.example;

public class Camisa {

    private String tecido;
    private String tamanho;
    private String estampa;

    // Constructor
    public Camisa(String tecido, String tamanho, String estampa) {
        this.tecido = tecido;
        this.tamanho = tamanho;
        this.estampa = estampa;
    }
    String mensagem = " ";
    String vestir() {
        mensagem = "Você está vestindo a camisa de tamanho " + tamanho;
        return mensagem;
    }

    String passar() {

        mensagem = "Você está passando a camisa de tecido " + tecido;
        return mensagem;
    }

    String remendar() {

        mensagem = "Você está remendando a camisa com estampa " + estampa;
        return mensagem;
    }
}
