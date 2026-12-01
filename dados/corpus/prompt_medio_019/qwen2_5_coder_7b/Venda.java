import java.util.ArrayList;
import java.util.List;

class Venda {
    private Vendedor vendedor;
    private List<Produto> produtos;
    private List<Integer> quantidades;

    public Venda(Vendedor vendedor) {
        this.vendedor = vendedor;
        this.produtos = new ArrayList<>();
        this.quantidades = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        produtos.add(produto);
        quantidades.add(quantidade);
    }

    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < produtos.size(); i++) {
            total += produtos.get(i).getPreco() * quantidades.get(i);
        }
        return total;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }
}
