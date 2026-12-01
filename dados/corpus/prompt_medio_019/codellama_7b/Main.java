package br.com.exercicio;

public class Main {
    public static void main(String[] args) {
        Vendedor vendedor1 = new Vendedor("João");
        Vendedor vendedor2 = new Vendedor("Maria");

        Produto produto1 = new Produto("Lápis", 1.50, 10);
        Produto produto2 = new Produto("Borracha", 2.00, 5);
        Produto produto3 = new Produto("Caderno", 5.00, 2);

        Venda venda1 = new Venda(vendedor1);
        venda1.adicionarProduto(produto1, 10);
        venda1.adicionarProduto(produto2, 5);

        Venda venda2 = new Venda(vendedor2);
        venda2.adicionarProduto(produto1, 15);
        venda2.adicionarProduto(produto3, 2);

        vendedor1.adicionarVenda(venda1);
        vendedor2.adicionarVenda(venda2);

        vendedor1.apresentarHistorico();
        vendedor2.apresentarHistorico();
    }
}
