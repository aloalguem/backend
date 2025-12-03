import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        int computador = random.nextInt(101);
        if (computador == 0) {
            computador++;
        }
        int used = 0;
        System.out.println("Bem vindo ao jogo de adivinhação");
        System.out.println("Insira o número de tentativas: ");
        int tries = scan.nextInt();

        while(used < tries){
            System.out.println("Insira um palpite entre 1 e 100: ");
            int x = scan.nextInt();

            if(x == computador){
                used++;
                System.out.println("Você acertou o número em " + used + " tentativa!");
                used = tries + 1;
            }else if(x < computador){
                used++;
                System.out.println("O número especial é maior!");
            }else{
                used++;
                    System.out.println("O número especial é menor!");
            }
            }
        if(used == tries){
            System.out.println("Você perdeu!");
            System.out.println("Número secreto: " + computador);
            System.out.println("Tentativas feitas: " + used);
        }


    }
}