package exemploAula;

public class ServicoCompra {

    private ServicoFrete servicoFrete;

    public ServicoCompra(ServicoFrete servicoFrete) {
        this.servicoFrete = servicoFrete;
    }

    public Double calcularPrecoCompra(Compra compra) {
        return servicoFrete.calcularFrete(compra) + compra.getValor();
    }

    public double calcularCompraPix(Compra compra) {
        return servicoFrete.calcularFrete(compra) + compra.getValor();
    }

    public double calcularCompraBoleto(Compra compra) {
        double juros = compra.getValor() * 0.01;
        return servicoFrete.calcularFrete(compra) + compra.getValor();
    }

    public double calcularCompraParcelada(Compra compra) {
        double juros = 0.0;
        if (compra.getTipoPagamento().equals("parcelado")) {
            juros = compra.getValor() * 0.1;
        }
        return juros;
    }
}