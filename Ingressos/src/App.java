import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in); //criação scanner

        //entrada no cinema
        System.out.println("****Bem-vindo(s) ao cinema****");
        System.out.println("Por favor, informe o nome do filme que deseja assistir: ");
        String nomeFilme = sc.nextLine();
        System.out.println("Deseja assistir o filme dublado? ");
        boolean dublado = sc.nextBoolean();
        System.out.println("Deseja assistir o filme legendado? ");
        boolean legendado = sc.nextBoolean();
        System.out.println("Quantos bilhete quer comprar? ");
        int membrosFamilia = sc.nextInt();

        //criação instâncias
        if(membrosFamilia == 1){
            System.out.println("Qual a sua idade? ");
            int idade = sc.nextInt();
            if(idade < 16 || idade >= 60){ //desconto meia entrada com base na idade
                MeiaEntrada ingresso2 = new MeiaEntrada(nomeFilme, legendado, dublado);
                System.out.printf("\n*****Você escolheu o filme: %s\n****Dublado: %b\n***Legendado: %b\n**Comprou %d bilhete(s)\n", nomeFilme, dublado, legendado, membrosFamilia);
                System.out.println("*Você pagará: R$ " + ingresso2.valorReal());
            }
            else{ //bilhete normal
                Ingresso ingresso1 = new Ingresso(nomeFilme, legendado, dublado);
                System.out.printf("\n*****Você escolheu o filme: %s\n****Dublado: %b\n***Legendado: %b\n**Comprou %d bilhete(s)\n", nomeFilme, dublado, legendado, membrosFamilia);
                System.out.println("*Você pagará: R$ " + ingresso1.valorReal()); 
            }
        } 
        else if(membrosFamilia > 3){ //desconto familia
            Familia ingresso3 = new Familia(membrosFamilia, nomeFilme, legendado, dublado);
            System.out.printf("\n*****Você escolheu o filme: %s\n****Dublado: %b\n***Legendado: %b\n**Comprou %d bilhete(s)\n", nomeFilme, dublado, legendado, membrosFamilia);
            System.out.println("*Você pagará: R$ " + ingresso3.valorReal(membrosFamilia));
        }
        else if(membrosFamilia > 1 || membrosFamilia <= 3){ //bilhete normal
            Ingresso ingresso1 = new Ingresso(nomeFilme, legendado, dublado);
            System.out.printf("\n*****Você escolheu o filme: %s\n****Dublado: %b\n***Legendado: %b\n**Comprou %d bilhete(s)\n", nomeFilme, dublado, legendado, membrosFamilia);
            System.out.println("*Você pagará: R$ " + (ingresso1.valorReal()) * membrosFamilia);
        }
        sc.close();//fechar scanner
    }
}
