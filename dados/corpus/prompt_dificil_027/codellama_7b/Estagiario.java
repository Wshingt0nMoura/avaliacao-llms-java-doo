class Estagiario extends Funcionario {
    private int mesesTrabalhados;

    public Estagiario(String nome, double salarioBase, int mesesTrabalhados) {
        super(nome, salarioBase);
        this.mesesTrabalhados = mesesTrabalhados;
    }

    public int getMesesTrabalhados() {
        return mesesTrabalhados;
    }

    @Override
    public double calcularBonificacao() {
        return getSalarioBase() + (getMesesTrabalhados() * 0.1);
    }
}
