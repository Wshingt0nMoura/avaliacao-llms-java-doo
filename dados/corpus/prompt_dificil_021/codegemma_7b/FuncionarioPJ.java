public class FuncionarioPJ extends Funcionario {
    private double taxaDeLucro;

    public FuncionarioPJ(String nome, double salarioBase, double taxaDeLucro) {
        super(nome, salarioBase);
        this.taxaDeLucro = taxaDeLucro;
    }

    @Override
    public double calcularRemuneracaoFinal() {
        return getSalarioBase() * (1 + taxaDeLucro);
    }
}
