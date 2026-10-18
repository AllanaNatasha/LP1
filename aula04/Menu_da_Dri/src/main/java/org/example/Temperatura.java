package org.example;

public class Temperatura {
    String temperatura(int jan, int fev, int mar, int abr, int mai, int jun, int jul, int ago, int set, int out, int nov, int dez) {
        double media;
        String mensagem = " ";
        int soma = jan + fev + mar + abr + mai + jun + jul + ago + set + out + nov + dez;

        media = soma / 12;
        if (media < 18) {
            mensagem = "Média anual: " + media + "ºC\nEm SJC a temperatura em geral é fria";
        } else {
            mensagem = "Média anual: " + media + "ºC\nEm SJC a temperatura em geral é agradável";
        }
        return mensagem;
    }
}