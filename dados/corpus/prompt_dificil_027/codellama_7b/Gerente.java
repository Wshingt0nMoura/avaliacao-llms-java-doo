class Gerente extends Funcionario {
    private double comissao;

    public Gerente(String nome, double salarioBase, double comissao) {
        super(nome, salarioBase);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    @Override
    public double calcularBonificacao() {
        return getSalarioBase() + getComissao();
    }
}
