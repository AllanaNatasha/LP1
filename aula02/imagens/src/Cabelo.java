import java.util.Scanner;

public class Cabelo {
    //atributos da classe
    private String cor;
    private double tamanho;
    private String textura;

    public Cabelo(String cor, double tamanho, String textura){
        this.cor = cor;
        this.tamanho = tamanho;
        this.textura = textura;
    }

    Scanner s = new Scanner(System.in);
    void pintar(){
        IO.println("""
                \nEscolha a cor da sua mudança de visual:
                1-Castanho chocolate
                2-Marsala
                3-Ruivo acobreado
                4-Roxo ameixa 
                5-Turquesa 
                """);
        int nova_cor = s.nextInt();
        if (nova_cor == 1){
            this.cor = "castanho chocolate";
        } else if (nova_cor == 2){
            this.cor = "marsala";
        } else if (nova_cor == 3){
            this.cor = "ruivo acobreado";
        } else if (nova_cor == 4){
            this.cor = "roxo ameixa";
        } else if (nova_cor == 5){
            this.cor = "turquesa";
        } else {
            IO.println("A cor não está disponível no nosso salão.");
        }
    }

    void cortar() {
        IO.println("Quantos centímetros você gostaria de cortar?");
        double cm = s.nextDouble();

        this.tamanho = this.tamanho - (cm + 2);
        IO.println("O seu cabelo está pronto! Ele está com " + this.tamanho
                + "cm, foi preciso tirar um pouquinho mais :)");
    }

    void lavar(){
        IO.println("O seu cabelo está limpo e hidratado ♥");
    }

}
