public class Exposicao {

    private String data;
    private String local;
    private String artista;

        //constructor
    public Exposicao(String data, String local, String artista){
        this.data = data;
        this.local = local;
        this.artista = artista;
    }
    public String getVisitar(){
        return data + local + artista;
    }
    void organizar(){
        IO.println("Você está organizando a exposição na galeria...");
    }
    void getObservar(){
        IO.println("Você está observando a obra do artista "+artista);
    }
}
