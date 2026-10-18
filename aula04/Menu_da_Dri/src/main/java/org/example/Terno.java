package org.example;

public class Terno {

    private String cor;
    private String tamanho;
    private String tecido;

    // Constructor
    public Terno(String cor, String tamanho, String tecido) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.tecido = tecido;
    }

    String mensagem = " ";

   String engomar() {
        mensagem = "Você está engomando o terno de tecido " + tecido;
        return mensagem;
    }

   String lavar() {

        mensagem = "Você está lavando o terno " + cor + " de tamanho " + tamanho;
       return mensagem;
    }

   String passar() {

        mensagem = "Você está passando o terno";
       return mensagem;
    }
}