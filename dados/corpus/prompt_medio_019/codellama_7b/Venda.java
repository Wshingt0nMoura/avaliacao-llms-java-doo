package br.com.exercicio;

import java.util.ArrayList;
import java.util.List;

public class Venda {
    private Vendedor vendedor;
    private List<Produto> produtos;

    public Venda(Vendedor vendedor) {
        this.vendedor = vendedor;
        this.produtos = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        produtos.add(new Produto(produto, quantidade));
    }

    public double calcularValorTotal() {
        double valorTotal = 0;
        for (Produto produto : produtos) {
            valorTotal += produto.getPreco() * produto.getQuantidade();
        }
        return valorTotal;
    }

    public void apresentarHistorico() {
        System.out.println("Histórico de vendas de " + vendedor.getNome());
        for (Produto produto : produtos) {
            System.out.println(produto.getNome() + " - " + produto.getQuantidade());
        }
    }
}
