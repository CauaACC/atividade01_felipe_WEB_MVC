package servico;

import modelo.Pedido;

public class ProcessadorDePedido {
    private Estoque estoque;
    private Pagamento pagamento;

    public ProcessadorDePedido(Estoque estoque, Pagamento pagamento) {
        this.estoque = estoque;
        this.pagamento = pagamento;
    }

    public void processar(Pedido pedido) {
        if (estoque.verificarDisponibilidade(pedido.getLivro(), pedido.getQuantidade())) {
            double total = pedido.getLivro().getPreco() * pedido.getQuantidade();
            pagamento.processarPagamento(total);
            estoque.reduzirEstoque(pedido.getLivro(), pedido.getQuantidade());
            System.out.println("Pedido do livro '" + pedido.getLivro().getTitulo() + "' processado com sucesso para " + pedido.getCliente().getNome());
        } else {
            System.out.println("Livro indisponível em estoque.");
        }
    }
}
