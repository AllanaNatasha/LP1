package org.example;

import java.util.Scanner;

public class Cabelo {
    //atributos da classe
    private String cor;
    private double tamanho;
    private String textura;

    public Cabelo(String cor, double tamanho, String textura){
        this.cor = cor;
        this.tamanho = tamanho;
        this.textura = textura;
    }
    String mensagem = "";
    Scanner s = new Scanner(System.in);
    String pintar(){
        mensagem = "seu cabelo foi pintado de "+ this.cor;
        return mensagem;
    }

    String cortar() {
        double cm = this.tamanho + 1.5;
        mensagem = "O seu cabelo está pronto! Ele está com " + cm + "cm a menos, foi preciso tirar um pouquinho mais :)";
        return mensagem;
    }

    String lavar(){

        mensagem = ("O seu cabelo "+this.textura+" está limpo e hidratado ♥");
        return mensagem;
    }

}
