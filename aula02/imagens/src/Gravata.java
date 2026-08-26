public class Gravata {

    private String textura;
    private String estampa;
    private String modelo;

    // Constructor
    public Gravata(String textura, String estampa, String modelo) {
        this.textura = textura;
        this.estampa = estampa;
        this.modelo = modelo;
    }

    void amarrar() {
        IO.println("Você está amarrando a gravata " + modelo + " com estampa " + estampa + ".");
    }

    void pendurar() {
        IO.println("Você está pendurando a gravata, agora ela está guardada.");
    }

    void passar() { //usar esta na main
        this.textura = "lisa";
        IO.println("Você está passando a gravata agora ela está " + textura);
    }
}