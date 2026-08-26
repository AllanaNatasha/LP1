//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IO.println("""
            MENU EXERCÍCIOS:
            1-Verificação de Múltiplo
            2-Sistema de Login Simplificado
            3-Compra com desconto
            4-Temperatura
            5-Os trinta e cinco camelos
            6-Calculadora de viagem
            7-Aluguel de carro
            """);
    Scanner s = new Scanner(System.in);
    int op;
    op = s.nextInt();
    if (op == 1) {
        IO.println("Verificação de Múltiplo\n");
        Multiplo m = new Multiplo();
        m.multip();

    } else if (op == 2) {
        IO.println("Sistema de Login Simplificado\n");
        Login l = new Login();
        l.login();

    } else if (op == 3) {
        IO.println("Compra com desconto\n");
        CompraComDesconto comp = new CompraComDesconto();
        comp.compra();

    } else if (op == 4){
        IO.println("Temperatura");
        Temperatura t = new Temperatura();
        t.temperatura();

    } else if (op == 5){
        IO.println("Os trinta e cinco camelos");
        Camelo cam = new Camelo();
        cam.camelo();

    } else if (op == 6){
        IO.println("Calculadora de viagem");
        CalculadoraViagem c = new CalculadoraViagem();
        c.calculadora();

    } else if (op == 7){
        IO.println("Aluguel de carro");
        AluguelCarro a = new AluguelCarro();
        a.aluguel();

    } else {
        IO.println("Opção inválida");
    }
}