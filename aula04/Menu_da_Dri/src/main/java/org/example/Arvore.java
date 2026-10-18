package org.example;

public class Arvore {
    String mensagem = " ";
    private String folhagem;
    private String especie;
    private double tamanho;

    // Constructor
    public Arvore(String folhagem, String especie, double tamanho) {
        this.folhagem = folhagem;
        this.especie = especie;
        this.tamanho = tamanho;
    }

    String cair() {
        mensagem = "As folhas de "+ folhagem + " da árvore da espécie " + especie + " estão caindo ♥♥♥";
        return mensagem;
    }

    String crescer() {
        tamanho = tamanho + 0.68;
        mensagem = "A árvore da espécie " + especie + " está crescendo \ntamanho total: " + tamanho + "cm";
        return mensagem;
    }

    String florescer() {
        mensagem = "A árvore da espécie " + especie + " está florescendo ❀❀❀";
        return mensagem;
    }
}
