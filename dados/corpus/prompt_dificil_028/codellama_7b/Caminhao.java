// Classe Caminhao
public class Caminhao implements Transportavel {
    private double custo;

    public Caminhao(double custo) {
        this.custo = custo;
    }

    @Override
    public double calcularCusto() {
        return custo;
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("Caminhao:");
        System.out.println("Custo: " + custo);
    }
}
