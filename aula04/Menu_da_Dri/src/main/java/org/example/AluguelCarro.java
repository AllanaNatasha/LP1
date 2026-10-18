package org.example;
import java.util.Scanner;

public class AluguelCarro {
    String aluguel(int qtd_dias, double km){
        double total;
        double excedente;
        double aluguel = 67.50;
        String volta = " ";

        if (km > 200) {
            excedente = (km - 200) * 0.5;
            total = (aluguel * qtd_dias) + excedente;
            volta = "O total do seu aluguel ficou em R$" + String.format("%.2f", total);
        }
        else {
            total = aluguel * qtd_dias;
            volta = "O total do seu aluguel ficou em R$" + String.format("%.2f", total);

        }
        return volta;

    }
}
