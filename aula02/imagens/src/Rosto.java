public class Rosto {

    private String olho;
    private String nariz;
    private String boca;

    // Constructor
    public Rosto(String olho, String nariz, String boca) {
        this.olho = olho;
        this.nariz = nariz;
        this.boca = boca;
    }

    void hidratar() {
        IO.println("Você está hidratando o rosto.");
    }

    void limpar() {
        IO.println("Você está limpando o rosto.");
    }

    void maquiar() {
        IO.println("Você está maquiando o rosto.");
    }
}
