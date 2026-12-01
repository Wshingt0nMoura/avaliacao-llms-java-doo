public class FuncionarioCLT extends Funcionario {
    private double bonus;

    public FuncionarioCLT(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularRemuneracaoFinal() {
        return getSalarioBase() + bonus;
    }
}
