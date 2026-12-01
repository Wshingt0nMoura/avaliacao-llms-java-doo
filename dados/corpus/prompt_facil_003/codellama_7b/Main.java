public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Produto X", 10.0, 10);

        System.out.println("Valor total do estoque: " + produto.calcularValorTotalEstoque());

        produto.adicionarUnidades(5);
        System.out.println("Quantidade disponível: " + produto.quantidadeEstoque);

        produto.removerUnidades(15);
        System.out.println("Quantidade disponível: " + produto.quantidadeEstoque);
    }
}
