import java.util.Scanner;
public class Bicicleta {
    private String cor;
    private String modelo;
    private String marca;

    Scanner s = new Scanner(System.in);
    // Constructor
    public Bicicleta (String cor, String modelo, String marca) {
        this.cor = cor;
        this.modelo = modelo;
        this.marca = marca;
    }
    void quebrar(){
        IO.println("Sua bike " + modelo + " da marca " + marca + " da cor " + cor + " quebrou :( ");
    }

    void pedalar(){
        IO.println("Você está pedalando!");
    }

    public void setCor(String cor){
        IO.println("Escolha a nova cor da sua bike:\n1-Rosa\n2-Roxo\n \nDigite o número da cor:");
        int op = s.nextInt();
        if (op == 1){
            this.cor = "Rosa";
            IO.println ("Sua bike agora é "+this.cor);
        } else if (op == 2){
            this.cor = "Roxo";
            IO.println ("Sua bike agora é "+this.cor);
        } else {
            IO.println ("Essa cor não está disponível");
        }
    }


}