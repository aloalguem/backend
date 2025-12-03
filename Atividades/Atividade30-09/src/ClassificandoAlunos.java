import java.util.Scanner;

public class ClassificandoAlunos {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Insira a nota do aluno: ");
        double nota = scan.nextDouble();

        System.out.println("Insira a frequencia do aluno em porcentagem: ");
        int freq = scan.nextInt();

        if(freq < 75){
            System.out.println("Reprovado com a nota: " + nota + " e frequência de " + freq + "%");

        }else{
            if(nota >= 7){
                System.out.println("Aprovado com a nota: " + nota + " e frequência de " + freq + "%");
            }else if(nota>=6){
                System.out.println("Recuperação com a nota: " + nota + " e frequência de " + freq + "%");
            }else{
                System.out.println("Curso de nivelamento com a nota: " + nota + " e frequência de " + freq + "%");
            }
        }

    }
}
