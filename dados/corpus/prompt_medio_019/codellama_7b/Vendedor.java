package br.com.exercicio;

import java.util.ArrayList;
import java.util.List;

class Vendedor {
    private String nome;
    private List<Venda> vendas;

    public Vendedor(String nome) {
        this.nome = nome;
        this.vendas = new ArrayList<>();
    }

    public void adicionarVenda(Venda venda) {
        vendas.add(venda);
    }

    public void apresentarHistorico() {
        System.out.println("Histórico de vendas de " + nome);
        for (Venda venda : vendas) {
            System.out.println("Valor total: " + venda.calcularValorTotal());
            venda.apresentarHistorico();
        }
    }
}
