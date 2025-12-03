import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Insira a temperatura em Celsius: ");
        double c = scan.nextDouble();

        double f = c * (9/5) + 32;

        System.out.println("A temperatura em fahrenheit é °" + f );

        scan.close();
    }
}