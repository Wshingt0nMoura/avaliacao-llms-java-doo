import java.util.ArrayList;
import java.util.List;

class Vendedor {
    private String nome;
    private List<Venda> vendas;

    public Vendedor(String nome) {
        this.nome = nome;
        this.vendas = new ArrayList<>();
    }

    public void realizarVenda(Venda venda) {
        vendas.add(venda);
    }

    public String getNome() {
        return nome;
    }

    public List<Venda> getVendas() {
        return vendas;
    }

    public double calcularTotalVendas() {
        double total = 0;
        for (Venda venda : vendas) {
            total += venda.calcularValorTotal();
        }
        return total;
    }
}
