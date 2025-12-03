import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        String product1 = "Computador";
        String product2 = "Mesa de escritório";
        int age = 30;
        int code = 5290;
        char gender = 'F';
        double price1 = 2100.0;
        double price2 = 650.50;
        double measure = 53.234567;

        System.out.println(product1 + ", cujo preço é R$" + price1);
        System.out.println(product2 + ", cujo preço é R$" + price2);
        System.out.println("Registro: "+ age + "anos, código "+  code +", gênero: " +gender);
        System.out.println("Medida com oito casas decimais: " + measure);
        System.out.printf("Ponto decimal dos EUA: %f%n", measure);
        Locale.setDefault(Locale.US);
        System.out.printf("Roteado(com 3 casas decimais) %.3f%n", measure );


    }
}