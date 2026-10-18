package org.example;

public class Compra {
    String compra(double arroz, double feijao, double oleo, double acucar, double cafe, double macarrao, double farinha, double fuba, double molho, double sal) {
        String mensagem = " ";
        double desconto = 0;
        double soma = (arroz + feijao + oleo + acucar + cafe + macarrao + farinha + fuba + molho + sal);

        if (soma > 100) {
            desconto = (soma * 0.9);
            mensagem = "A compra teve um desconto de 10% \n\nNota fiscal: \n" +
                    "1 - Arroz tipo 1,5kg: " + arroz +
                    "\n1 - Feijão carioca 2kg: " + feijao +
                    "\n1 - Óleo de soja 900ml: " + oleo +
                    "\n1 - Açúcar refinado 1kg: " + acucar +
                    "\n1 - Café torrado e moído 250g: " + cafe +
                    "\n1 - Macarrão parafuso 500g" + macarrao +
                    "\n1 - Farinha de mandioca 1kg" + farinha +
                    "\n1 - Fubá de milho 500g" + fuba +
                    "\n1 - Extrato de tomate 300g" + molho +
                    "\n1 - Sal refinado 1kg" + sal +
                    "\n1 - Total: " + desconto;
        } else {
            desconto = soma;
            mensagem = "\nNota fiscal: \n" +
                    "1 - Arroz tipo 1,5kg: " + arroz +
                    "\n1 - Feijão carioca 2kg: " + feijao +
                    "\n1 - Óleo de soja 900ml: " + oleo +
                    "\n1 - Açúcar refinado 1kg: " + acucar +
                    "\n1 - Café torrado e moído 250g: " + cafe +
                    "\n1 - Macarrão parafuso 500g" + macarrao +
                    "\n1 - Farinha de mandioca 1kg" + farinha +
                    "\n1 - Fubá de milho 500g" + fuba +
                    "\n1 - Extrato de tomate 300g" + molho +
                    "\n1 - Sal refinado 1kg" + sal +
                    "\n1 - Total: " + desconto;
        }

        return mensagem;
    }

}