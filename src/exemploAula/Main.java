package exemploAula;

public class Main {
    private static String valorCompra;

    public static void main(String[] args) {
        Compra compra1 = new Compra(99,"Joao", 5);

        ServicoFrete servicoFrete = new ServicoFrete();

        ServicoCompra servicoCompra = new ServicoCompra(servicoFrete);

        try {
            double valorCompra = servicoCompra.calcularPrecoCompra(compra1);

            System.out.println("A compra do " + compra1.getNomeCliente() + "ficou com o total de R$" + valorCompra);
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("A compra do " + compra1.getNomeCliente() + " ficou com o total de: R$" + valorCompra);

    }
}
