class Moto extends Veiculo {
    private double consumoCombustivel;

    public Moto(String marca, String modelo, int ano, double consumoCombustivel) {
        super(marca, modelo, ano);
        this.consumoCombustivel = consumoCombustivel;
    }

    @Override
    public double calcularConsumo() {
        return consumoCombustivel;
    }
}
