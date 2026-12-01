public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Notebook", 1200.0, 10);
        System.out.println("Valor total do estoque: " + produto.calcularValorTotalDoEstoque());
        produto.adicionarUnidades(5);
        System.out.println("Valor total do estoque após adição: " + produto.calcularValorTotalDoEstoque());
        produto.removerUnidades(3);
        System.out.println("Valor total do estoque após remoção: " + produto.calcularValorTotalDoEstoque());
    }
}
