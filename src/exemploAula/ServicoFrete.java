package exemploAula;

public class ServicoFrete {
    private static double frete = 10;
    public Double calcularFrete(Compra compra) {
        double freteEfetivo = frete;
        if (compra.getQuantidadeItens() > 10) {
            freteEfetivo += 10;
        }
        return freteEfetivo;
    }
}
