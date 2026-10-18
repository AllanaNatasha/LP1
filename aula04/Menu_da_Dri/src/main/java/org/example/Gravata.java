package org.example;

public class Gravata {

    private String textura;
    private String estampa;
    private String modelo;

    // Constructor
    public Gravata(String textura, String estampa, String modelo) {
        this.textura = textura;
        this.estampa = estampa;
        this.modelo = modelo;
    }
    String mensagem = " ";
    String amarrar() {
        mensagem = "Você está amarrando a gravata " + modelo + " com estampa " + estampa + ".";
        return mensagem;
    }

    String pendurar() {

        mensagem = "Você está pendurando a gravata, agora ela está guardada.";
        return mensagem;
    }

    String passar() { //usar esta na main
        this.textura = "lisa";
        mensagem = "Você está passando a gravata agora ela está " + textura;
        return mensagem;
    }
}