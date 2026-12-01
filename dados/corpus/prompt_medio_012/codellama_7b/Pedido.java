// Classe Pedido
public class Pedido {
    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemPedido(produto, quantidade));
    }

    public double calcularValorTotal() {
        double valorTotal = 0;
        for (ItemPedido item : itens) {
            valorTotal += item.getProduto().getPreco() * item.getQuantidade();
        }
        return valorTotal;
    }

    public void exibirResumo() {
        System.out.println("Resumo do pedido:");
        for (ItemPedido item : itens) {
            System.out.println(item.getProduto().getNome() + " - " + item.getQuantidade() + " unidades");
        }
        System.out.println("Valor total: " + calcularValorTotal());
    }
}
