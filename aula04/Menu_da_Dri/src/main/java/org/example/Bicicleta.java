package org.example;

import java.util.Scanner;
public class Bicicleta {
    private String cor;
    private String modelo;
    private String marca;

    public Bicicleta (String cor, String modelo, String marca) {
        this.cor = cor;
        this.modelo = modelo;
        this.marca = marca;
    }
    String mensagem = "";
    String quebrar(){
        mensagem = "Sua bike " + modelo + " da marca " + marca + " quebrou :( ";
        return mensagem;
    }

    String pedalar(){
        mensagem = "Você está pedalando!";
        return mensagem;
    }

    public String setCor(String cor){

        this.cor = "Rosa";
        mensagem = "Sua bike agora é "+ this.cor;
        return mensagem;
    }


}