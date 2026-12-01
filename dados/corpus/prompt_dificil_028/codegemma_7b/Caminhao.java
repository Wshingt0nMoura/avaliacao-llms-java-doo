class Caminhao implements Transportavel {
    private double distancia;
    private double custoPorKm;

    public Caminhao(double distancia, double custoPorKm) {
        this.distancia = distancia;
        this.custoPorKm = custoPorKm;
    }

    @Override
    public double calcularCustoTransporte() {
        return distancia * custoPorKm;
    }

    @Override
    public void apresentarInformacoesDeslocamento() {
        System.out.println("Tipo de transporte: Caminhao");
        System.out.println("Distância: " + distancia + " km");
        System.out.println("Custo por km: R$ " + custoPorKm);
        System.out.println("Custo total do transporte: R$ " + calcularCustoTransporte());
    }
}
