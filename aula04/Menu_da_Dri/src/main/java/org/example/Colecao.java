package org.example;

public class Colecao {

    private String tipo;
    private int quantidade;
    private double valor;

    // Constructor
    public Colecao(String tipo, int quantidade, double valor) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valor = valor;
    }
    String mensagem = " ";
    String adicionar() {
        quantidade = quantidade + 1;
        mensagem = "Um item foi adicionado à coleção. Quantidade atual: " + quantidade;
        return mensagem;
    }

    String retirar() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            mensagem = "Um item foi retirado da coleção. Quantidade atual: " + quantidade;
        } else {
            mensagem = "Não há itens para retirar.";
        }
        return mensagem;
    }

    String vender() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            mensagem = "Um item da coleção foi vendido pelo valor de R$ " + valor;
        } else {
            mensagem = "Não há itens disponíveis para venda :(";
        }
        return mensagem;
    }
}
