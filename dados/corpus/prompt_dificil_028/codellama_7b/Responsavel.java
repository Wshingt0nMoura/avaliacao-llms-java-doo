// Classe Responsavel
public class Responsavel {
    private Transportavel transportavel;

    public Responsavel(Transportavel transportavel) {
        this.transportavel = transportavel;
    }

    public double calcularCusto() {
        return transportavel.calcularCusto();
    }

    public void apresentarInformacoes() {
        transportavel.apresentarInformacoes();
    }
}
