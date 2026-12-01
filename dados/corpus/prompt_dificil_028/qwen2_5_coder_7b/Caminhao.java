public class Caminhao implements Transportavel {
    private String modelo;
    private double capacidade;
    private double distancia;

    public Caminhao(String modelo, double capacidade, double distancia) {
        this.modelo = modelo;
        this.capacidade = capacidade;
        this.distancia = distancia;
    }

    @Override
    public double calcularCusto() {
        return capacidade * distancia * 0.1; // Simulação de custo baseado em capacidade e distância
    }

    @Override
    public void apresentarInformacoes() {
        System.out.println("Caminhão: " + modelo + ", Capacidade: " + capacidade + ", Distância: " + distancia);
    }
}
