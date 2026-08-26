public class Pessoa {

    private String nome;
    private int idade;
    private double altura;

    // Constructor
    public Pessoa(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
    }

    void pedalar() {
        IO.println(nome + " está pedalando!");
    }

    void rir() {
        IO.println(nome + " está rindo!");
    }

    void gritar() {
        IO.println(nome + " está gritando!");
    }
}
