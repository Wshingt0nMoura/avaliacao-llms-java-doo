public class Desenvolvedor extends Funcionario {
    private int projetosConcluidos;

    public Desenvolvedor(String nome, double salarioBase, int projetosConcluidos) {
        super(nome, salarioBase);
        this.projetosConcluidos = projetosConcluidos;
    }

    @Override
    public double calcularBonificacao() {
        return salarioBase * 0.05 * projetosConcluidos;
    }
}
