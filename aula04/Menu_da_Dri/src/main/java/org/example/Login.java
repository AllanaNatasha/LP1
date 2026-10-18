package org.example;

import java.util.Scanner;

public class Login {
    String login(int entrada){
        int senha = 1998;
        String mensagem = " ";

        if (senha == entrada) {
           mensagem= "♥ Acesso permitido ♥";
        }
       else {
           mensagem = "Acesso negado :(";
        }
        return mensagem;
    }
}
