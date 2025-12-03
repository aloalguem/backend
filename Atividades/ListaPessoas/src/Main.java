import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
       String[] pessoas = new String[10];
       int contador = 1;

       while(true) { //loop para mexer na lista

           System.out.println("Escolha uma opção: ");
           System.out.println("Adicionar aluno: 1");
           System.out.println("Remover aluno: 2");
           System.out.println("Verificar a lista: 3");
           System.out.println("Sair: 0 ");
           int opcao = scan.nextInt();   //escolhe uma opção
           scan.nextLine();

           switch(opcao){ //opção de adicionar aluno
                case 1:
                   if(contador < pessoas.length){ //se a quantidade de pessoas na lista for menor do que o limite, continua o programa
                       System.out.println("Digite o nome do aluno à ser adicionado: ");
                       String nome = scan.nextLine();
                       pessoas[contador] = nome; //vai assimilar o nome digitado com o número que o contador estiver
                       contador++; //aumenta o contador para preparar o proximo nome
                       System.out.println("Aluno adicionado com sucesso");
                   }else {
                       System.out.println("A lista está cheia");
                   }
                    break;
                case 2: //opção de remover alguém da lista
                    System.out.println("Digite o número do aluno à ser removido: ");
                    int x = scan.nextInt();

                    if(x >= 0 && x < contador){ //se o número escolhido estiver dentro da lista, remove
                        pessoas[x] = null; //apaga o numero escolhido
                        System.out.println("Aluno removido");
                        for (int i = x; i < contador - 1; i++) {
                            pessoas[i] = pessoas[i + 1];
                        }
                        pessoas[contador - 1] = null;
                        contador--;
                    }else{
                        System.out.print("Esse aluno não existe");
                    }
                    break;
                case 3: //opção de visualizar a lista
                    System.out.println("Lista de pessoas:");
                    for (int i = 0; i < contador; i++) {
                        System.out.println(i + "- " + pessoas[i]);
                    }
                    break;
                case 0: //opção de sair
                    System.out.println("Saindo...");
                    scan.close();
                    return;
                default:
                    //opção inválida
                    System.out.println("Opção inválida. Aperte enter para continuar ou 0 para sair.");



            }
        }
    }
    }