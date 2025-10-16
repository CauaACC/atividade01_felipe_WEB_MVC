package servico;

import modelo.Livro;

public class GerenciadorDeEstoque implements Estoque {
    @Override
    public boolean verificarDisponibilidade(Livro livro, int quantidade) {
        return livro.getQuantidadeEmEstoque() >= quantidade;
    }

    @Override
    public void reduzirEstoque(Livro livro, int quantidade) {
        livro.reduzirEstoque(quantidade);
    }
}
