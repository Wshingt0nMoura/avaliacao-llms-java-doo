class Venda {
    private Vendedor vendedor;
    private List<ItemVenda> itens;

    public Venda(Vendedor vendedor) {
        this.vendedor = vendedor;
        this.itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        itens.add(new ItemVenda(produto, quantidade));
    }

    public double calcularValorTotal() {
        return itens.stream().mapToDouble(item -> item.getValorTotal()).sum();
    }

    public List<ItemVenda> getItens() {
        return itens;
    }
}
