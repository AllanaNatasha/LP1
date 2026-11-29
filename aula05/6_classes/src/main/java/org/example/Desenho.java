package org.example;

public class Desenho {
    private long id;
    private String estilo;
    private String cor;
    private String autor;
    private String mensagem = "";

    public Desenho(String estilo, String cor, String autor) {
        this.estilo = estilo;
        this.cor = cor;
        this.autor = autor;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getEstilo() {
        return estilo;
    }

    public String getCor() {
        return cor;
    }

    public String getAutor() {
        return autor;
    }

    public String esbocar() {
        mensagem = "O artista " + autor + " está esboçando um desenho no estilo " + estilo;
        return mensagem;
    }

    public String pintar() {
        mensagem = "O artista " + autor + " está pintando o desenho com a cor " + cor;
        return mensagem;
    }

    public String apagar() {
        mensagem = "Você está apagando o desenho.";
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - estilo " + estilo + ", cor " + cor + ", autor " + autor;
    }
}
