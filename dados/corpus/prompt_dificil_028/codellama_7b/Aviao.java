// Classe Aviao
public class Aviao implements Transportavel {
    private double custo;

    public Aviao(double custo) {
        this.custo = custo;
    }

    @Override
    public double calcularCusto() {
        return custo;
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("Aviao:");
        System.out.println("Custo: " + custo);
    }
}
