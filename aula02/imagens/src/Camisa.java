public class Camisa {

    private String tecido;
    private String tamanho;
    private String estampa;

    // Constructor
    public Camisa(String tecido, String tamanho, String estampa) {
        this.tecido = tecido;
        this.tamanho = tamanho;
        this.estampa = estampa;
    }

    void vestir() {
        IO.println("Você está vestindo a camisa de tamanho " + tamanho);
    }

    void passar() {
        IO.println("Você está passando a camisa de tecido " + tecido);
    }

    void remendar() {
        IO.println("Você está remendando a camisa com estampa " + estampa);
    }
}
