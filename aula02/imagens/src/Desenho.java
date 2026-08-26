import java.util.Scanner;
public class Desenho {

    private String estilo;
    private String cor;
    private String autor;

    Scanner s = new Scanner(System.in);
    // Constructor
    public Desenho(String estilo, String cor, String autor) {
        this.estilo = estilo;
        this.cor = cor;
        this.autor = autor;
    }

    void esbocar() {
        IO.println("O artista " + autor + " está esboçando um desenho no estilo " + estilo);
    }

    void pintar() {
        IO.println("Escolha a cor para pintar o desenho");
        String nova_cor = s.next();
        cor = nova_cor;
        IO.println("O artista " + autor + " está pintando o desenho com a cor " + cor);
    }

    void apagar() {
        IO.println("Você está apagando o desenho.");
    }
}
