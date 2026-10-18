package org.example;

import java.util.Scanner;
//trocar o void pro String
public class CalculadoraViagem {
    String calculadora(double dist, double combustivel){
        double consumo;
        double total;
        String resposta = " ";

        consumo = dist / 12;
        System.out.print("Você vai precisar de "+ String.format("%.2f", consumo)+"l de gasoline");
        if (dist > 500) {
            total = (combustivel*consumo)*0.95;
            resposta = "Você vai precisar de "+ String.format("%.2f", consumo)+"l de gasolina \nTotal com 5% de desconto: R$"+ String.format("%.2f", total);
        }
        else {
            total = (combustivel*consumo);
            resposta ="Você vai precisar de "+ String.format("%.2f", consumo)+"l de gasolina \nTotal: R$"+String.format("%.2f", total);
        }
        return resposta;
    }
}
