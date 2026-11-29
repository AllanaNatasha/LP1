package org.example;

public class Colecao {
    private long id;
    private String tipo;
    private int quantidade;
    private double valor;
    private String mensagem = "";

    public Colecao(String tipo, int quantidade, double valor) {
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValor() {
        return valor;
    }

    public String adicionar() {
        quantidade = quantidade + 1;
        mensagem = "Um item foi adicionado à coleção. Quantidade atual: " + quantidade;
        return mensagem;
    }

    public String retirar() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            mensagem = "Um item foi retirado da coleção. Quantidade atual: " + quantidade;
        } else {
            mensagem = "Não há itens para retirar.";
        }
        return mensagem;
    }

    public String vender() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            mensagem = "Um item da coleção foi vendido pelo valor de R$ " + valor;
        } else {
            mensagem = "Não há itens disponíveis para venda :(";
        }
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - tipo " + tipo + ", quantidade " + quantidade + ", valor R$ " + valor;
    }
}
