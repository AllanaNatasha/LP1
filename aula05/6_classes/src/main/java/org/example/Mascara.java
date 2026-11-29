package org.example;

public class Mascara {
    private long id;
    private String material;
    private String estampa;
    private String estilo;
    private String mensagem = "";

    public Mascara(String material, String estampa, String estilo) {
        this.material = material;
        this.estampa = estampa;
        this.estilo = estilo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMaterial() {
        return material;
    }

    public String getEstampa() {
        return estampa;
    }

    public String getEstilo() {
        return estilo;
    }

    public String pendurar() {
        mensagem = "Você está pendurando a máscara";
        return mensagem;
    }

    public String restaurar() {
        mensagem = "Você está restaurando a máscara de estilo " + estilo;
        return mensagem;
    }

    public String produzir() {
        mensagem = "Você está produzindo uma máscara de " + material + " com estampa " + estampa;
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - material " + material + ", estampa " + estampa + ", estilo " + estilo;
    }
}
