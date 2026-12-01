class Navio implements Transportavel {
    private double distancia;
    private double custoPorKm;

    public Navio(double distancia, double custoPorKm) {
        this.distancia = distancia;
        this.custoPorKm = custoPorKm;
    }

    @Override
    public double calcularCustoTransporte() {
        return distancia * custoPorKm;
    }

    @Override
    public void apresentarInformacoesDeslocamento() {
        System.out.println("Tipo de transporte: Navio");
        System.out.println("Distância: " + distancia + " km");
        System.out.println("Custo por km: R$ " + custoPorKm);
        System.out.println("Custo total do transporte: R$ " + calcularCustoTransporte());
    }
}
