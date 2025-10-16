package atividadeEmSala;

import atividadeEmSala.modelos.*;
import atividadeEmSala.servicos.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Clean Code", "Robert C. Martin", 100, 50);
        Livro livro2 = new Livro("Use a Cabeça! Java", "Kathy Sierra e Bert Bates", 200, 50);
        Cliente cliente = new Cliente("Joao Gabriel", 1199999999);

        Pedido pedido = new Pedido(cliente);
        pedido.addLivro(livro1, 1);
        pedido.addLivro(livro2, 4);

        GerenciadorEstoque gerenciadorEstoque = new GerenciadorEstoque();
        ProcessadorPedido processadorPedido = new ProcessadorPedido(gerenciadorEstoque);

        System.out.println("Verificando disponibilidade de livros..");

        boolean disponivel = gerenciadorEstoque.verificarDisponibilidade(
                Arrays.asList(livro1, livro2),
                1
        );
        if (disponivel) {
            processadorPedido.processar(pedido);
        } else {
            System.out.println("Estoque insuficiente em um ou mais livros");
        }
    }
}
