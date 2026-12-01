public class FuncionarioCLT extends Funcionario {
    private double adicionalInsalubridade;

    public FuncionarioCLT(String nome, double salarioBase, double adicionalInsalubridade) {
        super(nome, salarioBase);
        this.adicionalInsalubridade = adicionalInsalubridade;
    }

    @Override
    public double calcularRemuneracaoFinal() {
        return getSalarioBase() + adicionalInsalubridade;
    }
}
