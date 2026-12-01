public class Estoque {
    private String nomeProduto;
    private int quantidadeDisponivel;

    public Estoque(String nomeProduto, int quantidadeDisponivel) {
        this.nomeProduto = nomeProduto;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void adicionarUnidades(int unidades) {
        if (unidades < 0) {
            throw new IllegalArgumentException("Não é possível adicionar uma quantidade negativa.");
        }
        quantidadeDisponivel += unidades;
    }

    public void retirarUnidades(int unidades) {
        if (unidades < 0) {
            throw new IllegalArgumentException("Não é possível retirar uma quantidade negativa.");
        }
        if (unidades > quantidadeDisponivel) {
            throw new IllegalArgumentException("Não há quantidade suficiente em estoque.");
        }
        quantidadeDisponivel -= unidades;
    }

}
