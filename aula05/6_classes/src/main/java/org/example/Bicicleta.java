package org.example;

public class Bicicleta {
    private long id;
    private String cor;
    private String modelo;
    private String marca;
    private String mensagem = "";

    public Bicicleta(String cor, String modelo, String marca) {
        this.cor = cor;
        this.modelo = modelo;
        this.marca = marca;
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

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public String quebrar() {
        mensagem = "Sua bike " + modelo + " da marca " + marca + " quebrou :( ";
        return mensagem;
    }

    public String pedalar() {
        mensagem = "Você está pedalando!";
        return mensagem;
    }

    public String setCor(String cor) {
        this.cor = cor;
        mensagem = "Sua bike agora é " + this.cor;
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - " + marca + " " + modelo + " (" + cor + ")";
    }
}
