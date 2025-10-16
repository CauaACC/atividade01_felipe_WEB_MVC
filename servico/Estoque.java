package servico;

import modelo.Livro;

public interface Estoque {
    boolean verificarDisponibilidade(Livro livro, int quantidade);
    void reduzirEstoque(Livro livro, int quantidade);
}
