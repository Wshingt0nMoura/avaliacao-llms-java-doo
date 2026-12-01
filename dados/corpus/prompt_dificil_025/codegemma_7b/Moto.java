class Moto extends Veiculo {

    private double consumoPorKm;

    public Moto(String marca, String modelo, int ano, double consumoPorKm) {
        super(marca, modelo, ano);
        this.consumoPorKm = consumoPorKm;
    }

    @Override
    public double calcularConsumo() {
        return consumoPorKm;
    }
}
