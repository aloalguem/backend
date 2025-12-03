import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Insira o valor do produto: ");
        double valor = scan.nextDouble();

        System.out.println("Insira a porcentagem do desconto sem o símbolo de porcentagem: ");
        double desconto = scan.nextDouble();

        double desconto2 = valor * (desconto/100);

        double precoFinal = valor - desconto2;

        System.out.println("O valor final do produto é de R$" + precoFinal);

        scan.close();
    }
}
