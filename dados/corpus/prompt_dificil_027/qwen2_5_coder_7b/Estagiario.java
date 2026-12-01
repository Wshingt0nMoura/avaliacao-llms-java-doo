public class Estagiario extends Funcionario {
    private int horasExtras;

    public Estagiario(String nome, double salarioBase, int horasExtras) {
        super(nome, salarioBase);
        this.horasExtras = horasExtras;
    }

    @Override
    public double calcularBonificacao() {
        return salarioBase * 0.02 * horasExtras;
    }
}
