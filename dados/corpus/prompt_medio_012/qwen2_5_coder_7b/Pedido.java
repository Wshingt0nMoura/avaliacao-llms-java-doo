import java.util.ArrayList;
import java.util.List;

class Pedido {
    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        itens.add(new ItemPedido(produto, quantidade));
    }

    public double calcularValorTotal() {
        return itens.stream().mapToDouble(ItemPedido::calcularSubtotal).sum();
    }

    public void exibirResumo() {
        System.out.println("Resumo do Pedido:");
        for (ItemPedido item : itens) {
            System.out.println(item.getProduto().getNome() + " - Quantidade: " + item.getQuantidade() + " - Subtotal: R$" + item.calcularSubtotal());
        }
        System.out.println("Valor Total: R$" + calcularValorTotal());
    }

}
