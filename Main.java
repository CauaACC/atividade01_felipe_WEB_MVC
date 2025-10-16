import modelo.*;
import servico.*;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Clean Code", "Robert C. Martin", 120.0, 5);
        Cliente cliente = new Cliente("Claudio", "Claudio@gmail.com");
        Pedido pedido = new Pedido(cliente, livro, 2);

        Estoque estoque = new GerenciadorDeEstoque();
        Pagamento pagamento = new PagamentoCartao();
        ProcessadorDePedido processador = new ProcessadorDePedido(estoque, pagamento);

        processador.processar(pedido);
    }
}
