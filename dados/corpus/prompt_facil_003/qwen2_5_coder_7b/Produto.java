public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("Quantidade em estoque não pode ser negativa.");
        }
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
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

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        this.preco = preco;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("Quantidade em estoque não pode ser negativa.");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public double calcularValorTotalDoEstoque() {
        return preco * quantidadeEmEstoque;
    }

    public void adicionarUnidades(int unidades) {
        if (unidades < 0) {
            throw new IllegalArgumentException("Unidades não podem ser negativas.");
        }
        quantidadeEmEstoque += unidades;
    }

    public void removerUnidades(int unidades) {
        if (unidades < 0) {
            throw new IllegalArgumentException("Unidades não podem ser negativas.");
        }
        if (unidades > quantidadeEmEstoque) {
            throw new IllegalArgumentException("Não há unidades suficientes em estoque para remover.");
        }
        quantidadeEmEstoque -= unidades;
    }

}
