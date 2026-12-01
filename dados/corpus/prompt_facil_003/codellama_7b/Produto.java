public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto(String nome, double preco, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public double calcularValorTotalEstoque() {
        return this.preco * this.quantidadeEstoque;
    }

    public void adicionarUnidades(int quantidade) {
        if (quantidade >= 0) {
            this.quantidadeEstoque += quantidade;
        } else {
            throw new IllegalArgumentException("A quantidade deve ser maior ou igual a zero.");
        }
    }

    public void removerUnidades(int quantidade) {
        if (quantidade <= this.quantidadeEstoque) {
            this.quantidadeEstoque -= quantidade;
        } else {
            throw new IllegalArgumentException("A quantidade a ser removida é maior do que a quantidade disponível.");
        }
    }
}
