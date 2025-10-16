package atividadeEmSala.servicos;

import atividadeEmSala.modelos.Livro;
import java.util.List;

public class GerenciadorEstoque {
    public boolean verificarDisponibilidade(List<Livro> livros, int quantidade) {
        return livros.stream().allMatch(l -> l.getEstoque() >= quantidade);
    }

    public void atualizarEstoque(Livro livro, int quantidade) {
        livro.reduzirEstoque(quantidade);
    }
}
