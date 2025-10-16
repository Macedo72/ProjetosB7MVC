package atividadeEmSala.servicos;

import atividadeEmSala.modelos.Pedido;
import atividadeEmSala.modelos.Livro;

public class ProcessadorPedido {
    private GerenciadorEstoque gerenciadorEstoque;

    public ProcessadorPedido(GerenciadorEstoque gerenciadorEstoque) {
        this.gerenciadorEstoque = gerenciadorEstoque;
    }

    public void processar(Pedido pedido) {
        if (pedido.isFinalizado()) {
            throw new IllegalStateException("O pedido ja foi finalizado");
        }

        pedido.getItens().forEach((livro, quantidade) -> {
            gerenciadorEstoque.atualizarEstoque(livro, quantidade);
        });
        pedido.finalizar();
        System.out.printf("Pedido finalizado com sucesso! Total: R$ %.2f%n", pedido.calcularTotal());

    }
}
