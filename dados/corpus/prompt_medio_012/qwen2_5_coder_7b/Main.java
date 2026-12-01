public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Lápis", 2.50);
        Produto p2 = new Produto("Caderno", 15.00);

        Pedido pedido = new Pedido();
        pedido.adicionarProduto(p1, 10);
        pedido.adicionarProduto(p2, 2);

        pedido.exibirResumo();
    }
}
