public class Gerente extends Funcionario {
    private int anosDeServico;

    public Gerente(String nome, double salarioBase, int anosDeServico) {
        super(nome, salarioBase);
        this.anosDeServico = anosDeServico;
    }

    @Override
    public double calcularBonificacao() {
        return salarioBase * 0.1 * anosDeServico;
    }
}
