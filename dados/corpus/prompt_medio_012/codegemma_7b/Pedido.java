class Pedido {
    private List<ItemPedido> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public double calcularValorTotal() {
        return itens.stream().mapToDouble(ItemPedido::calcularValor).sum();
    }

    public void exibirResumo() {
        System.out.println("Resumo do Pedido:");
        for (ItemPedido item : itens) {
            System.out.println(item.getProduto().getNome() + " - R$ " + item.calcularValor());
        }
        System.out.println("Valor Total: R$ " + calcularValorTotal());
    }
}
