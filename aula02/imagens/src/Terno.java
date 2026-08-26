public class Terno {

    private String cor;
    private String tamanho;
    private String tecido;

    // Constructor
    public Terno(String cor, String tamanho, String tecido) {
        this.cor = cor;
        this.tamanho = tamanho;
        this.tecido = tecido;
    }

    void engomar() {
        IO.println("Você está engomando o terno de tecido " + tecido);
    }

    void lavar() {
        IO.println("Você está lavando o terno " + cor + " de tamanho " + tamanho);
    }

    void passar() {
        IO.println("Você está passando o terno");
    }
}