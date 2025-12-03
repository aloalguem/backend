import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scan.nextInt();

        if(idade < 18){
            System.out.println("Você possui autorização dos seus pais? (Sim/Não) ");
            scan.nextLine();
            String auth = scan.nextLine();
            if (idade>=16 & auth.equalsIgnoreCase("Sim")  ) {
                System.out.println("Você pode entrar no evento.");
            } else if (idade >= 16){
                System.out.println("Você precisa da autorização de seus pais para entrar no evento.");
            }else {
                System.out.println("Você não tem idade o suficiente para entrar no evento.");
            }
        }else{
            System.out.println("Você pode entrar no evento");
        }

            scan.close();
        }
    }
