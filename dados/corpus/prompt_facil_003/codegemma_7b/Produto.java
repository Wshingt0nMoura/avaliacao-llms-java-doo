public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public double calcularValorTotalEstoque() {
        return preco * quantidadeEmEstoque;
    }

    public void adicionarUnidades(int unidades) {
        if (unidades > 0) {
            quantidadeEmEstoque += unidades;
        }
    }

    public void removerUnidades(int unidades) {
        if (unidades > 0 && unidades <= quantidadeEmEstoque) {
            quantidadeEmEstoque -= unidades;
        } else {
            throw new IllegalArgumentException("Quantidade inválida para remover.");
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }
}
