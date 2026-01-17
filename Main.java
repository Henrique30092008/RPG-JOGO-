import java.util.Scanner;

public class Main {

    public static void main(String []args) {

        Scanner sc = new Scanner(System.in);


        Work b1 = new Work();
        b1.nome =  "Sasuke";
        b1.health = 1200;
        b1.damage = 400;

        Work b2 = new Work();
        b2.nome = "Naruto";
        b2.health = 1150;
        b2.damage = 580;

        System.out.println("[1] para Sasuke, [2] para Naruto: ");
        int escolha = sc.nextInt();

        switch (escolha) {
            case 1:
                System.out.println("Você escolheu Sasuke. Deseja prosseguir com o ataque? (1 para Sim / 2 para Não)");
                int prosseguir = sc.nextInt();

                if(prosseguir == 1){
                    b1.ataque(b2);

                } else {

                    System.out.println("Boa escolha.");
                }

                break;

            case 2:
                System.out.println("Você escolheu Naruto. Deseja prosseguir com o ataque? (1 para Sim / 2 para Não)");
                int prosseguir1 = sc.nextInt();

                if(prosseguir1 == 1){
                    b1.ataque(b1);

                } else {

                    System.out.println("Boa escolha.");
                }
                break;
        
            default:
                System.out.println("Numero invalido. ");
                break;
        }
    }
}