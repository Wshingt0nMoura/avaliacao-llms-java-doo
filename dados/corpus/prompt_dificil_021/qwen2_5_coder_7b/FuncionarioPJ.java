public class FuncionarioPJ extends Funcionario {
    private double aliquotaIR;

    public FuncionarioPJ(String nome, double salarioBase, double aliquotaIR) {
        super(nome, salarioBase);
        this.aliquotaIR = aliquotaIR;
    }

    @Override
    public double calcularRemuneracaoFinal() {
        return getSalarioBase() * (1 - aliquotaIR);
    }
}
