package exemploAula;

public class ServicoFreteVariavel extends ServicoFrete {

    @Override
    public Double calcularFrete(Compra compra) {
        // posso add uma nova logica aqui
        return super.calcularFrete(compra); // porem nao posso alterar o comportamento da classe pai (Liskov)
    }

    public Double calcularFreteVariavel(Compra compra) {
        // realiza uma regra de negocio especifica para frete variavel
        return 100.00;
    }
}
