public class Estoque {

    private String nomeProduto;
    private int quantidadeDisponivel;

    public Estoque(String nomeProduto, int quantidadeDisponivel) {
        this.nomeProduto = nomeProduto;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void adicionarUnidades(int quantidade) {
        if (quantidade > 0) {
            this.quantidadeDisponivel += quantidade;
        } else {
            throw new IllegalArgumentException("Quantidade inválida.");
        }
    }

    public void removerUnidades(int quantidade) {
        if (quantidade > 0 && quantidade <= quantidadeDisponivel) {
            this.quantidadeDisponivel -= quantidade;
        } else {
            throw new IllegalArgumentException("Quantidade inválida ou insuficiente.");
        }
    }

    public int consultarQuantidade() {
        return quantidadeDisponivel;
    }

    public static void main(String[] args) {
        Estoque estoque = new Estoque("Notebook", 10);

        estoque.adicionarUnidades(5);
        System.out.println("Quantidade atual: " + estoque.consultarQuantidade()); // Saída: 15

        estoque.removerUnidades(3);
        System.out.println("Quantidade atual: " + estoque.consultarQuantidade()); // Saída: 12

        try {
            estoque.adicionarUnidades(-2); // Lança exceção IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Saída: Quantidade inválida.
        }
    }
}
