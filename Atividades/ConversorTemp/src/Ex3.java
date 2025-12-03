import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        System.out.println("Insira o valor da compra: ");
        double valor = scan.nextDouble();

        System.out.println("Insira o valor em dinheiro entregado ao caixa: ");
        double dinheiro = scan.nextDouble();

        double troco = dinheiro - valor;

        System.out.println("O valor do troco é R$" + troco);

        scan.close();
    }
}
