package org.example;

public class Mascara {

    private String material;
    private String estampa;
    private String estilo;

    // Constructor
    public Mascara(String material, String estampa, String estilo) {
        this.material = material;
        this.estampa = estampa;
        this.estilo = estilo;
    }
    String mensagem = " ";
   String pendurar() {
        mensagem = "Você está pendurando a máscara";
        return mensagem;
    }

   String restaurar() {

        mensagem = "Você está restaurando a máscara de estilo " + estilo;
       return mensagem;
    }

   String produzir() {
        mensagem = "Você está produzindo uma máscara de " + material + " com estampa " + estampa;
       return mensagem;
    }
}