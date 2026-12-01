public class Main {

    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem(new ItemPedido(new Produto("Camisa", 50.0), 2));
        pedido.adicionarItem(new ItemPedido(new Produto("Calça", 80.0), 1));

        pedido.exibirResumo();
    }
}
