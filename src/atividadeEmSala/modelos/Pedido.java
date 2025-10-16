package atividadeEmSala.modelos;

import java.util.HashMap;
import java.util.Map;

public class Pedido {
    public String calcularTotal;
    private Cliente cliente;
    private Map<Livro, Integer> itens = new HashMap<>();
    private boolean finalizado = false;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void addLivro (Livro livro, int quantidade) {
        itens.put(livro, quantidade);
    }


    public Map<Livro, Integer> getItens() {
        return itens;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public Pedido(boolean finalizado) {
        this.finalizado = finalizado;
    }

    public double calcularTotal() {
        if (itens == null || itens.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Map.Entry<Livro, Integer> item : itens.entrySet()) {
            total += item.getKey().getPreco() * item.getValue();
        }
        return total;
    }

    public void finalizar() {

    }
}
