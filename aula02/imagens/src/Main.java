import java.util.Scanner;

void main() {
    IO.println("""
            Menu:
            1-Árvore
            2-Bicicleta
            3-Cabelo
            4-Camisa
            5-Coleção
            6-Desenho
            7-Exposição
            8-Gravata
            9-Máscara
            10-Pessoa
            11-Rosto
            12-Terno
            """);
    Scanner s = new Scanner(System.in);
    IO.print("Escolha uma opção: ");
    int op = s.nextInt();
    if (op == 1){
        Arvore a = new Arvore("coriácea","Costela de Adão",100.0);
        a.crescer();
    } else if (op == 2){
        Bicicleta b = new Bicicleta("branca","Mountain Bike","Caloi");
        b.setCor("branca");
    } else if (op == 3){
        String cor;
        double tamanho;
        String textura;
        String nome;


        IO.println("""
            Bem vinda ao salão Moon Beauty ☾
            Preencha sua ficha que já iremos lhe atender
            """);
        IO.print("Nome: ");
        nome = s.next();
        IO.print("Cor atual do cabelo: ");
        cor = s.next();
        IO.print("Tamanho atual em centímetros: ");
        tamanho = s.nextDouble();
        IO.print("Textura dos fios: ");
        textura = s.next();

        IO.println("""
            ☾ Serviços disponíveis no Moon Beauty ☾
            1- Pintar
            2- Cortar
            3- Lavar
            
            Digite o número do procedimento que deseja realizar:
            """);
        int opcao = s.nextInt();
        Cabelo c = new Cabelo(cor,tamanho,textura);
        if (opcao == 1){
            c.pintar();
        } else if (opcao == 2){
            c.cortar();
        } else if (opcao == 3){
            c.lavar();
        } else {
            IO.println("serviço indisponível");
        }

    } else if (op == 4){
        Camisa c = new Camisa("tricoline","M","pied poule");
        c.remendar();
    } else if (op == 5){
        Colecao c = new Colecao("Cerâmicas",25,1000000.00);
        c.adicionar();
    } else if (op == 6){
        Desenho d = new Desenho("Mangá","preto","Allana Natasha");
        d.pintar();
    } else if (op == 7){
        Exposicao e = new Exposicao("12/11/2026","Rua Abaeté","Sara Andrade");
        e.getVisitar();
    } else if (op == 8){
        Gravata g = new Gravata("amassada","poá","borboleta");
        g.passar();
    } else if (op == 9){
        Mascara m = new Mascara("cerâmica","florida","romântico");
        m.pendurar();
    } else if (op == 10){
        Pessoa p = new Pessoa("Natasha",28,1.65);
        p.gritar();
    } else if (op == 11){
        Rosto r = new Rosto("olho castanho","nariz empinado","boca rosada");
        r.limpar();
    } else if (op == 12){
        Terno t = new Terno("vinho","G","brim");
    } else {
        IO.println("indisponível");
    }




}
