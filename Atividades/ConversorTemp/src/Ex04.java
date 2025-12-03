import java.util.Scanner;

public class Ex04 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Insira o valor original do produto: ");
        float original = scan.nextFloat();

        System.out.println("Insira a porcentagem de desconto sem o símbolo de porcentagem: ");
        float desconto = scan.nextFloat();

        float icms = 17;

        float desconto2 = original * (desconto/100);
        float precoDesconto = original - desconto2;

        float precoIcms =  precoDesconto * (icms / 100);

        float precoFinal = precoDesconto + precoIcms;

        System.out.printf("Preço Original: R$%.2f%n", original);
        System.out.printf("Desconto: R$%.2f%n", desconto2);
        System.out.printf("Preço Com Desconto: R$%.2f%n", precoDesconto);
        System.out.printf("ICMS: R$%.2f%n", precoIcms);
        System.out.printf("Preço Final: R$%.2f%n", precoFinal);






    }
}
