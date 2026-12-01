public class Navio implements Transportavel {
    private String modelo;
    private double capacidade;
    private double distancia;

    public Navio(String modelo, double capacidade, double distancia) {
        this.modelo = modelo;
        this.capacidade = capacidade;
        this.distancia = distancia;
    }

    @Override
    public double calcularCusto() {
        return capacidade * distancia * 0.05; // Simulação de custo baseado em capacidade e distância
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("Navio: " + modelo + ", Capacidade: " + capacidade + ", Distância: " + distancia);
    }
}
