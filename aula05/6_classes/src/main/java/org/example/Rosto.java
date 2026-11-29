package org.example;

public class Rosto {
    private long id;
    private String olho;
    private String nariz;
    private String boca;
    private String mensagem = "";

    public Rosto(String olho, String nariz, String boca) {
        this.olho = olho;
        this.nariz = nariz;
        this.boca = boca;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getOlho() {
        return olho;
    }

    public String getNariz() {
        return nariz;
    }

    public String getBoca() {
        return boca;
    }

    public String hidratar() {
        mensagem = "Você está hidratando o rosto.";
        return mensagem;
    }

    public String limpar() {
        mensagem = "Você está limpando o rosto.";
        return mensagem;
    }

    public String maquiar() {
        mensagem = "Você está maquiando o rosto.";
        return mensagem;
    }

    @Override
    public String toString() {
        return "ID " + id + " - olho " + olho + ", nariz " + nariz + ", boca " + boca;
    }
}
