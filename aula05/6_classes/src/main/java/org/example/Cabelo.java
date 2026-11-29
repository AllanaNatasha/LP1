package org.example;

public class Cabelo {
    private long id;
    private String cor;
    private double tamanho;
    private String textura;
    private String mensagem = "";

    public Cabelo(String cor, double tamanho, String textura) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.textura = textura;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCor() {
        return cor;
    }

    public double getTamanho() {
        return tamanho;
    }

    public String getTextura() {
        return textura;
    }

    public String pintar() {
        mensagem = "seu cabelo foi pintado de " + this.cor;
        return mensagem;
    }

    public String cortar() {
        double cm = this.tamanho + 1.5;
        mensagem = "O seu cabelo está pronto! Ele está com " + cm + "cm a menos, foi preciso tirar um pouquinho mais :)";
        return mensagem;
    }

    public String lavar() {
        mensagem = ("O seu cabelo " + this.textura + " está limpo e hidratado ♥");
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - cor " + cor + ", tamanho " + tamanho + ", textura " + textura;
    }
}
