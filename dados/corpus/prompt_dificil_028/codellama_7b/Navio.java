// Classe Navio
public class Navio implements Transportavel {
    private double custo;

    public Navio(double custo) {
        this.custo = custo;
    }

    @Override
    public double calcularCusto() {
        return custo;
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("Navio:");
        System.out.println("Custo: " + custo);
    }
}
