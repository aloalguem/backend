import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    //Declara objetos
    static Scanner num = new Scanner(System.in);
    static List<Produtos> produtos = new ArrayList<>();
    static List<Clientes> clientes = new ArrayList<Clientes>();
    static Scanner str = new Scanner(System.in);
    static List<Vendas> vendas = new ArrayList<>();
    static int buscar;


    //Método principal
    public static void main(String[] args) {
        int opcao;
        int menu;
        int un;


        do {
            exibirMenu();
            opcao = num.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Saindo do sistema");
                    break;

                case 1:
                    do {
                        exibirMenuCadProduto();
                        menu = num.nextInt();

                        switch (menu) {
                            case 1:
                                cadastrarProduto();
                                break;
                            case 2:
                                exibirAllProdutos();
                                procurarProduto();

                                break;
                            case 3:
                                exibirAllProdutos();
                                excluirProduto();
                                break;
                            case 4:
                                exibirAllProdutos();
                                break;
                            default:
                                System.out.println("Insira uma opção válida! ");
                        }
                    } while (menu != 0);


                    break;

                case 2:
                    do {
                        exibirMenuCadClientes();
                        menu = num.nextInt();

                        switch (menu) {
                            case 1:
                                cadastrarCliente();
                                break;
                            case 2:
                                do {
                                    System.out.println("Selecione uma maneira de busca: ");
                                    System.out.println("Por nome (1)");
                                    System.out.println("Por cidade (2)");
                                    System.out.println("Voltar (0)");
                                    un = num.nextInt();
                                    switch (un) {
                                        case 1:
                                            procurarCliente();
                                            break;
                                        case 2:
                                            procurarClienteCidade();
                                            break;
                                        case 0:
                                            System.out.println("Voltando...");
                                            break;
                                        default:
                                            System.out.println("Selecione uma opção válida!");
                                    }
                                } while (un != 0);
                                break;
                            case 3:
                                exibirMenuCadClientes();
                                excluirCliente();
                                break;
                            case 4:
                                exibirAllClientes();
                                break;
                            default:
                                System.out.println("Insira uma opção válida! ");
                        }
                    } while (menu != 0);
                    break;

                case 3:
                    do {
                        exibirMenuVendas();
                        menu = num.nextInt();

                        switch (menu) {
                            case 1:
                                registrarVenda();
                                break;
                            case 2:
                                do {
                                    System.out.println("Listar todas as vendas ou uma específica: ");
                                    System.out.println("Listar todas(1)");
                                    System.out.println("Buscar uma específica(2)");
                                    System.out.println("Voltar (0)");
                                    un = num.nextInt();
                                    switch (un) {
                                        case 1:
                                            listarVendas();
                                            break;
                                        case 2:
                                            buscarVenda();
                                            break;
                                        case 0:
                                            System.out.println("Voltando...");
                                            break;
                                        default:
                                            System.out.println("Selecione uma opção válida!");
                                    }
                                } while (un != 0);
                                break;
                            case 3:
                                valorTotalVendas();
                                break;
                            case 4:
                                exibirAllClientes();
                                break;
                            default:
                                System.out.println("Insira uma opção válida! ");
                        }
                    } while (menu != 0);
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Selecione uma opção válida");
            }
        } while (opcao != 0);
        num.close();

    }

    //Códigos Não-Principais

    //Método do menu interativo
    static void exibirMenu() {


        System.out.println("\n--- Sistema do Brechó ---");
        System.out.println("Produtos (1)");
        System.out.println("Clientes (2)");
        System.out.println("Vendas (3)");
        System.out.println("Sair (0)");
        System.out.println("--- Digite a opção desejada ---");

    }

    //Método para exibir o menu de opções sobre produtos
    static void exibirMenuCadProduto() {
        System.out.println("\n--- Produtos ---");
        System.out.println("Cadastrar Produto (1)");
        System.out.println("Buscar Produto (2)");
        System.out.println("Excluir Produto (3)");
        System.out.println("Listar todos os produtos (4)");
        System.out.println("Voltar (0)");
        System.out.println("Digite a opção desejada: ");
    }

    //Método para exibir menu de opções sobre clientes
    static void exibirMenuCadClientes() {
        System.out.println("\n--- Cadastro de Cliente ---");
        System.out.println("Cadastrar Cliente (1)");
        System.out.println("Buscar Cliente por nome ou cidade (2)");
        System.out.println("Excluir Cliente (3)");
        System.out.println("Listar todos os clientes (4)");
        System.out.println("Voltar (0)");
        System.out.println("Digite a opção desejada: ");
    }

    //Método para exibir menu de vendas
    static void exibirMenuVendas() {
        System.out.println("\n--- Opções sobre vendas ---");
        System.out.println("Registrar Venda (1)");
        System.out.println("Listar Vendas (2)");
        System.out.println("Ver valor total de todas as vendas (3)");
        System.out.println("Listar vendas com todas as informações (4)");
        System.out.println("Voltar (0)");
        System.out.println("Digite a opção desejada: ");
    }

    //Método para cadastrar produto
    public static void cadastrarProduto() {
        System.out.println("Digite o nome do produto: ");
        String nome = str.nextLine();
        System.out.println("Digite o preço unitario do produto: ");
        float preco = num.nextFloat();
        System.out.println("Digite a quantidade em estoque");
        int quant = num.nextInt();
        System.out.println("Digite a marca do produto");
        String marca = str.nextLine();

        Produtos produto = new Produtos(nome, preco, quant, marca);
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    //Método para cadastrar clientes
    static void cadastrarCliente() {
        System.out.println("Digite o nome do cliente: ");
        String nome = str.nextLine();
        System.out.println("Digite a data de nascimento: (dd/mm/yyyy)");
        String dataNascimento = str.nextLine();
        System.out.println("Digite a cidade: ");
        String cidade = str.nextLine();

        Clientes cliente = new Clientes(nome, cidade, dataNascimento);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    static void exibirAllProdutos() {
        System.out.println("Exibindo a lista de produtos: ");
        for (int i = 0; i < produtos.size(); i++) {
            System.out.println(i + " - " + produtos.get(i).nome);
        }
    }

    static void procurarProduto() {
        if (produtos.isEmpty()) {
            System.out.println("Não há produtos cadastrados para gerar relatório.");
            return;
        }
        System.out.print("Digite o nome do produto: ");
        String nome = str.nextLine();

        boolean encontrado = false;
        for (Produtos produto : produtos) {
            if (produto.nome.toLowerCase().contains(nome.toLowerCase())) {
                System.out.println(produto.nome);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Produto não encontrado.");
        }
    }

    static void exibirAllClientes() {
        System.out.println("Exibindo a lista de Clientes: ");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + " - " + clientes.get(i).nome);
        }
    }

    static void procurarClienteCidade() {
        System.out.println("Digite a cidade: ");
        String cidade = str.nextLine();
        boolean encontrado = false;
        for (Clientes cliente : clientes) {
            if (cliente.cidade.toLowerCase().contains(cidade.toLowerCase())) {
                System.out.println(cliente.nome);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum cliente encontrado nessa cidade!");
        }


    }

    static void procurarCliente() {
        System.out.println("Digite o nome do cliente: ");
        String clienteNome = str.nextLine();
        boolean encontrado = false;
        for (Clientes cliente : clientes) {
            if (cliente.nome.toLowerCase().contains(clienteNome.toLowerCase())) {
                System.out.println(cliente.nome);
                System.out.println(cliente.dataNascimento);
                System.out.println(cliente.cidade);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nenhum cliente com esse nome encontrado!");
        }


    }

    static void alterarProduto() {
        System.out.println("Informe o produto a ser alterado (pelo indice) ");
        int opcaoAlterarProduto = num.nextInt();
        System.out.println("Informe o novo nome do produto: ");
        produtos.get(opcaoAlterarProduto).nome = str.nextLine();
        System.out.println("Nome do produto alterado com sucesso!");
        System.out.println(opcaoAlterarProduto + " - " + produtos.get(opcaoAlterarProduto).nome);
    }

    static void alterarCliente() {
        System.out.println("Informe o Cliente a ser alterado (pelo indice) ");
        int opcaoAlterarCadCliente = num.nextInt();
        System.out.println("Informe o novo nome do Cliente: ");
        clientes.get(opcaoAlterarCadCliente).nome = str.nextLine();
        System.out.println("Nome do Cliente alterado com sucesso!");
    }

    static void excluirProduto() {
        System.out.println("Informe o produto a ser excluído (pelo indice) ");
        int opcaoExcluirPaciente = num.nextInt();
        produtos.remove(opcaoExcluirPaciente);
        System.out.println("Produto excluído com sucesso!");
    }

    static void excluirCliente() {
        System.out.println("Informe o Cliente a ser excluído (pelo indice) ");
        int opcaoExcluirCliente = num.nextInt();
        clientes.remove(opcaoExcluirCliente);
        System.out.println("Cliente excluído com sucesso!");
    }

    static void registrarVenda() {
        System.out.println("Registro de Venda:");

        //Seleção do cliente
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado. Cadastre um cliente primeiro.");
            return;
        }
        exibirAllClientes();
        System.out.print("Digite o índice do cliente: ");
        int indiceCliente = num.nextInt();

        if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
            System.out.println("Índice de cliente inválido.");
            return;
        }
        Clientes cliente = clientes.get(indiceCliente);


        //Seleção do produto
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado. Cadastre um produto primeiro.");
            return;
        }
        exibirAllProdutos();
        System.out.print("Digite o índice do produto: ");
        int indiceProduto = num.nextInt();

        if (indiceProduto < 0 || indiceProduto >= produtos.size()) {
            System.out.println("Índice de produto inválido.");
            return;
        }
        Produtos produto = produtos.get(indiceProduto);


        System.out.print("Quantidade vendida: ");
        int quantidade = num.nextInt();
        System.out.print("Preço unitário: ");
        double precoUnitario = num.nextDouble();
        System.out.print("Data da venda (AAAA-MM-DD): ");
        String dataVenda = str.nextLine();

        try {
            vendas.add(new Vendas(cliente, produto, quantidade, precoUnitario, dataVenda));
            System.out.println("Venda registrada com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao registrar venda: Data de venda inválida.");
        }

    }


    static void buscarVenda() {
        if (vendas.isEmpty()) {
            System.out.println("Não há vendas registradas.");
            return;
        }
        System.out.println("Busca de Venda:");
        System.out.print("Digite o índice da venda: ");
        int indice = num.nextInt();

        if (indice < 0 || indice >= vendas.size()) {
            System.out.println("Índice de venda inválido.");
            return;
        }
        System.out.println(vendas.get(indice));
    }

    static void listarVendas() {
        if (vendas.isEmpty()) {
            System.out.println("Não há vendas registradas.");
            return;
        }
        System.out.println("Lista de Vendas:");
        for (Vendas venda : vendas) {
            System.out.println(venda);
        }
    }

    static void valorTotalVendas() {
        if (vendas.isEmpty()) {
            System.out.println("Não há vendas registradas.");
            return;
        }
        double total = 0;
        for (Vendas venda : vendas) {
            total += venda.getValorTotal();
        }
        System.out.println("Valor total das vendas: R$" + total);
    }
}