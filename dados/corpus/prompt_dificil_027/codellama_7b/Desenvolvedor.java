class Desenvolvedor extends Funcionario {
    private int anosExperiencia;

    public Desenvolvedor(String nome, double salarioBase, int anosExperiencia) {
        super(nome, salarioBase);
        this.anosExperiencia = anosExperiencia;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    @Override
    public double calcularBonificacao() {
        return getSalarioBase() + (getAnosExperiencia() * 0.1);
    }
}
