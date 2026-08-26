public class Arvore {

    private String folhagem;
    private String especie;
    private double tamanho;

    // Constructor
    public Arvore(String folhagem, String especie, double tamanho) {
        this.folhagem = folhagem;
        this.especie = especie;
        this.tamanho = tamanho;
    }

    void cair() {
        IO.println("As folhas da árvore da espécie " + especie + " estão caindo");
    }

    void crescer() {
        IO.println("A árvore da espécie " + especie + " está crescendo");
        tamanho = tamanho + 1.68;
    }

    void florescer() {
        IO.println("A árvore da espécie " + especie + " está florescendo ❀❀❀");
    }
}
