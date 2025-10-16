package exemploAula;

public class Compra {
    private double valor;
    private String nomeCliente;
    private int quantidadeItens;
    private String tipoDeCompra;
    private String tipoPagamento;

    public Compra(double valor, String nomeCliente, int quantidadeItens, String tipoDeCompra) {
        this.valor = valor;
        this.nomeCliente = nomeCliente;
        this.quantidadeItens = quantidadeItens;
        this.tipoDeCompra = tipoDeCompra;
    }

    public Compra(int valor, String joao, int quantidadeItens) {
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }

    public void setQuantidadeItens(int quantidadeItens) {
        this.quantidadeItens = quantidadeItens;
    }

    public String getTipoPagamento() {
        return tipoPagamento;
    }

    public void setTipoPagamento(String tipoPagamento) {
        this.tipoPagamento = tipoPagamento;
    }
}
