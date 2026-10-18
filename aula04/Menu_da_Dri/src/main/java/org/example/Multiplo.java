package org.example;

import java.util.Scanner;

public class Multiplo {
    String multip(int num1, int num2){
      String mensagem = " ";
        if (num1 % num2 == 0 ) {
            mensagem = num1 + " é divisível por " + num2;
        }
        else mensagem = num1 + " não é divisível " + num2;
        return mensagem;
    }

}
