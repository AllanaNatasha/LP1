import java.util.Scanner;

public class Multiplo {
    void multip(){
        int num1;
        int num2;
        IO.println("Digite um número");
        Scanner s = new Scanner(System.in);
        num1 = s.nextInt();
        IO.println("Digite um número");
        num2 = s.nextInt();
        if (num1 % num2 == 0 ) {
            System.out.println(num1 + " é divisível por " + num2);
        }
        else System.out.println(num1 + " não é divisível " + num2);
    }
}
