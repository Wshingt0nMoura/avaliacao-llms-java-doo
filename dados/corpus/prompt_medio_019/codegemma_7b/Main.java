public class Main {

    public static void main(String[] args) {
        Vendedor vendedor1 = new Vendedor("João");
        Produto produto1 = new Produto("Camisa", 50.0);
        Produto produto2 = new Produto("Calça", 100.0);

        Venda venda1 = new Venda(vendedor1);
        venda1.adicionarProduto(produto1, 2);
        venda1.adicionarProduto(produto2, 1);

        System.out.println("Valor total da venda: " + venda1.calcularValorTotal());
        System.out.println("Histórico de vendas de " + vendedor1.getNome() + ": " + vendedor1.getHistoricoDeVendas());
    }
}
