package exemploAula;

public interface InterfaceCompra {
    public Compra realizarPedido(String nomeCliente, int quantidadeItens, double valor);
    void realizarPagamento(Compra compra, String metodoPagamento);

    void calcularPrecoTotal(Compra compra);
}
