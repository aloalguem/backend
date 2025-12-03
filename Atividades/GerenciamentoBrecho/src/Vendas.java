public class Vendas {
    Clientes cliente;
    Produtos produto;
    int quantidade;
    double precoUnitario;
    String dataVenda;

    //Método construtor
    public Vendas(Clientes cliente, Produtos produto, int quantidade, double precoUnitario, String dataVenda){
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.dataVenda = dataVenda;
    }

    public double getValorTotal(){
        return quantidade * precoUnitario;
    }


}
