package org.example;

public class Pessoa {

    private String nome;
    private int idade;
    private double altura;

    // Constructor
    public Pessoa(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }
    String mensagem = " ";
    String pedalar() {
        mensagem = nome + " está pedalando!";
        return mensagem;
    }

    String rir() {

        mensagem = nome + " está rindo!";
        return mensagem;
    }

    String gritar() {

        mensagem = nome + " está gritando!";
        return mensagem;
    }
}
