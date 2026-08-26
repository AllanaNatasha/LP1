public class Mascara {

    private String material;
    private String estampa;
    private String estilo;

    // Constructor
    public Mascara(String material, String estampa, String estilo) {
        this.material = material;
        this.estampa = estampa;
        this.estilo = estilo;
    }

    void pendurar() {
        IO.println("Você está pendurando a máscara");
    }

    void restaurar() {
        IO.println("Você está restaurando a máscara de estilo " + estilo);
    }

    void produzir() {
        IO.println("Você está produzindo uma máscara de " + material + " com estampa " + estampa);
    }
}