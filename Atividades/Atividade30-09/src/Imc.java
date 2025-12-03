import java.util.Scanner;
import java.text.DecimalFormat;


public class Imc {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DecimalFormat format = new DecimalFormat("#.00");

        System.out.println("Insira sua altura em metros: ");
            double altura = scan.nextDouble();

        System.out.println("Insira seu peso em kg: ");
            double peso = scan.nextDouble();

        double IMC = peso / (altura * altura);

        if(IMC >= 40){
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Obesidade Grau 3");
        }else if(IMC >= 35){
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Obesidade Grau 2");
        }else if(IMC >= 30){
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Obesidade Grau 1");
        }else if(IMC >= 25){
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Sobrepeso");
        }else if(IMC >= 18.5){
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Peso Normal");
        }else{
            System.out.println("IMC: " + format.format(IMC));
            System.out.println("Classificação do IMC: Abaixo do peso");
        }
    }
}
