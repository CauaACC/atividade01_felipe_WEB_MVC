package modelo;

public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private int quantidadeEmEstoque;

    public Livro(String titulo, String autor, double preco, int quantidadeEmEstoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getTitulo() { return titulo; }
    public double getPreco() { return preco; }
    public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }

    public void reduzirEstoque(int quantidade) {
        if (quantidade <= quantidadeEmEstoque)
            quantidadeEmEstoque -= quantidade;
    }
}

