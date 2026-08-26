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

    void adicionar() {
        quantidade = quantidade + 1;
        IO.println("Um item foi adicionado à coleção. Quantidade atual: " + quantidade);
    }

    void retirar() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            IO.println("Um item foi retirado da coleção. Quantidade atual: " + quantidade);
        } else {
            IO.println("Não há itens para retirar.");
        }
    }

    void vender() {
        if (quantidade > 0) {
            quantidade = quantidade - 1;
            IO.println("Um item da coleção foi vendido pelo valor de R$ " + valor);
        } else {
            IO.println("Não há itens disponíveis para venda :(");
        }
    }
}
