public class Main {

    public static void main(String[] args) {
        Produto produto = new Produto("Notebook", 2500.0, 10);

        System.out.println("Valor total do estoque: " + produto.calcularValorTotalEstoque());

        produto.adicionarUnidades(5);

        System.out.println("Quantidade em estoque: " + produto.getQuantidadeEmEstoque());

        produto.removerUnidades(3);

        System.out.println("Quantidade em estoque: " + produto.getQuantidadeEmEstoque());
    }
}
