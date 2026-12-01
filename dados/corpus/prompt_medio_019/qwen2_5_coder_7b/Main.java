public class Main {
    public static void main(String[] args) {
        Vendedor vendedor1 = new Vendedor("João");
        Vendedor vendedor2 = new Vendedor("Maria");

        Produto produto1 = new Produto("Notebook", 1200);
        Produto produto2 = new Produto("Mouse", 50);

        Venda venda1 = new Venda(vendedor1);
        venda1.adicionarProduto(produto1, 1);
        venda1.adicionarProduto(produto2, 2);

        Venda venda2 = new Venda(vendedor2);
        venda2.adicionarProduto(produto1, 2);

        vendedor1.realizarVenda(venda1);
        vendedor2.realizarVenda(venda2);

        System.out.println("Vendas de " + vendedor1.getNome() + ": " + vendedor1.calcularTotalVendas());
        System.out.println("Vendas de " + vendedor2.getNome() + ": " + vendedor2.calcularTotalVendas());
    }
}
