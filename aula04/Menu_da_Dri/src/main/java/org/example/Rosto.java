package org.example;

public class Rosto {

    private String olho;
    private String nariz;
    private String boca;

    // Constructor
    public Rosto(String olho, String nariz, String boca) {
        this.olho = olho;
        this.nariz = nariz;
        this.boca = boca;
    }

    String mensagem = " ";

    String hidratar() {
        mensagem = "Você está hidratando o rosto.";
        return mensagem;
    }

    String limpar() {
        mensagem = "Você está limpando o rosto.";
        return mensagem;
    }

    String maquiar() {
        mensagem = "Você está maquiando o rosto.";
        return mensagem;
    }
}
